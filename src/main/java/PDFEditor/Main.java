package PDFEditor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {
        // Fall 1: Keine Argumente -> GUI starten
        if (args.length == 0) {
            // Optional: System Look & Feel für schönere Optik
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}

            // GUI im Event-Dispatch-Thread starten
            SwingUtilities.invokeLater(() -> {
                new ScriptEditor().setVisible(true);
            });
            return; // Hier beenden, damit nicht der CLI-Teil unten ausgeführt wird
        }

        // Fall 2: Argument vorhanden -> CLI Modus (wie bisher, für automatische Tests)
        String scriptPath = args[0];
        try {
            String scriptContent = Files.readString(Paths.get(scriptPath));
            ScriptParser parser = new ScriptParser();
            parser.executeScript(scriptContent);
        } catch (IOException e) {
            System.err.println("Fehler: " + e.getMessage());
        }
    }
}