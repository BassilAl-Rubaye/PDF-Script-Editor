package PDFEditor;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ScriptParser {

    private final PDFContext context;
    private final Map<String, Command> commands;

    public ScriptParser() {
        this.context = new PDFContext();
        this.commands = new HashMap<>();

        registerCommand("output", new CmdOutput());
        registerCommand("nextpage", new CmdNextPage());
        registerCommand("print", new CmdPrint());
        registerCommand("font", new CmdFont());
        registerCommand("table", new CmdTable());
        registerCommand("control", new CmdControl());

        registerCommand("symbol", new CmdSymbol());

        CmdImage cmdImage = new CmdImage();
        registerCommand("image", cmdImage);
        registerCommand("import", cmdImage);
    }

    public PDFContext getContext() {
        return context;
    }

    public void registerCommand(String name, Command cmd) {
        commands.put(name.toLowerCase(), cmd);
    }

    public void executeScript(String scriptContent) throws IOException {
        List<String> tokens = tokenize(scriptContent);
        List<String> currentArgs = new ArrayList<>();
        String currentCommandName = null;

        for (String token : tokens) {
            if (currentCommandName == null) {
                currentCommandName = token;
            } else if (token.equals(".")) {
                executeCommand(currentCommandName, currentArgs);
                currentCommandName = null;
                currentArgs.clear();
            } else {
                currentArgs.add(token);
            }
        }

        if (currentCommandName != null) {
            executeCommand(currentCommandName, currentArgs);
        }

        context.closeStream();

        if (context.getOutputPath() != null && context.getDocument() != null) {
            try {
                context.getDocument().save(context.getOutputPath());
                System.out.println("Gespeichert: " + context.getOutputPath());
            } catch (IOException e) {
                throw e;
            } finally {
                context.getDocument().close();
            }
        } else {
            // Laut Lastenheft ist das Verhalten hier nicht strikt definiert, aber sauber schließen ist gut.
            context.getDocument().close();
        }
    }

    private void executeCommand(String commandName, List<String> args) throws IOException {
        Command cmd = commands.get(commandName.toLowerCase());

        // FIX: Strikte Anforderung aus Lastenheft umsetzen (Abbruch bei Syntaxfehler)
        if (cmd == null) {
            throw new IOException("Syntaxfehler: Unbekannter Befehl '" + commandName + "'");
        }

        String[] argsArray = args.toArray(new String[0]);
        cmd.execute(context, argsArray);
    }

    private List<String> tokenize(String input) {
        List<String> tokens = new ArrayList<>();
        StringBuilder currentToken = new StringBuilder();

        boolean insideString = false;
        boolean insideMultiLineString = false;

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            if (i + 2 < input.length() && input.substring(i, i + 3).equals("\"\"\"")) {
                if (insideMultiLineString) {
                    tokens.add("\"" + currentToken.toString() + "\"");
                    currentToken.setLength(0);
                    insideMultiLineString = false;
                } else {
                    insideMultiLineString = true;
                }
                i += 2;
                continue;
            }

            if (insideMultiLineString) {
                if (c != '\n' && c != '\r') {
                    currentToken.append(c);
                }
                continue;
            }

            if (c == '"') {
                if (insideString) {
                    tokens.add("\"" + currentToken.toString() + "\"");
                    currentToken.setLength(0);
                    insideString = false;
                } else {
                    insideString = true;
                }
                continue;
            }

            if (insideString) {
                currentToken.append(c);
                continue;
            }

            if (Character.isWhitespace(c)) {
                if (currentToken.length() > 0) {
                    tokens.add(currentToken.toString());
                    currentToken.setLength(0);
                }
            } else if (c == '.') {
                if (currentToken.length() > 0) {
                    tokens.add(currentToken.toString());
                    currentToken.setLength(0);
                }
                tokens.add(".");
            } else {
                currentToken.append(c);
            }
        }

        if (currentToken.length() > 0) {
            tokens.add(currentToken.toString());
        }

        return tokens;
    }
}