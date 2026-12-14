package PDFEditor;

import org.apache.pdfbox.pdmodel.font.PDFont;

import java.io.IOException;

public class CmdPrint implements Command {

    @Override
    public void execute(PDFContext context, String[] args) throws IOException {
        String textToPrint = "";
        float wrapWidth = -1;
        float x = context.getCurrentX();
        float y = context.getCurrentY();
        String alignment = "left";

        for (int i = 0; i < args.length; i++) {
            String arg = args[i];

            // 1. Check auf @cell (Tabellenzelle)
            if (arg.startsWith("@cell")) {
                String coordString;
                // Fall A: "@cell 0,0" (getrennt)
                if (arg.equals("@cell") && i + 1 < args.length) {
                    coordString = args[++i];
                }
                // Fall B: "@cell0,0" (zusammen)
                else {
                    coordString = arg.replace("@cell", "").trim();
                }

                String[] parts = coordString.split(",");
                if (parts.length == 2 && context.getCurrentTable() != null) {
                    try {
                        int c = Integer.parseInt(parts[0].trim());
                        int r = Integer.parseInt(parts[1].trim());
                        TableDefinition tab = context.getCurrentTable();

                        if (r < tab.rows && c < tab.cols) {
                            // Layout: Etwas Padding in die Zelle
                            x = tab.cellX[r][c] + 4;
                            y = tab.cellY[r][c] - context.getCurrentFontSize() - 6;
                            wrapWidth = tab.colWidths.get(c) - 8;

                            context.setCurrentX(x);
                            context.setCurrentY(y);
                        }
                    } catch (Exception e) {
                        System.err.println("Warnung: Fehlerhafte @cell Angabe: " + coordString);
                    }
                }
            }
            // 2. Check auf @ (Absolute Position)
            else if (arg.startsWith("@")) {
                String coordString;
                // Fall A: "@ 100,200"
                if (arg.equals("@") && i + 1 < args.length) {
                    coordString = args[++i];
                }
                // Fall B: "@100,200"
                else {
                    coordString = arg.substring(1);
                }

                String[] parts = coordString.split(",");
                if (parts.length == 2) {
                    try {
                        x = Float.parseFloat(parts[0]);
                        y = Float.parseFloat(parts[1]);
                        context.setCurrentX(x);
                        context.setCurrentY(y);
                    } catch (Exception e) {
                    }
                }
            }
            // 3. Andere Parameter
            else if (arg.equals("width")) {
                if (i + 1 < args.length) {
                    wrapWidth = Float.parseFloat(args[i + 1]);
                    i++;
                }
            } else if (arg.equals("left") || arg.equals("center") || arg.equals("right")) {
                alignment = arg;
            } else if (arg.startsWith("\"")) {
                textToPrint = arg.replace("\"", "").replace("\\n", "\n");
            }
        }

        if (textToPrint.isEmpty()) return;

        // Ab hier: Zeichnen
        float fontSize = context.getCurrentFontSize();
        PDFont font = context.getCurrentFont();
        float leading = 1.2f * fontSize;

        context.getContentStream().beginText();
        context.getContentStream().setFont(font, fontSize);
        context.getContentStream().setNonStrokingColor(context.getCurrentColor());
        context.getContentStream().newLineAtOffset(x, y);

        String[] words = textToPrint.split(" ");
        StringBuilder currentLine = new StringBuilder();

        for (String word : words) {
            String testLine = currentLine.length() == 0 ? word : currentLine + " " + word;
            float width = (font.getStringWidth(testLine) / 1000f) * fontSize;

            if (wrapWidth > 0 && width > wrapWidth) {
                printLine(context, currentLine.toString(), alignment, wrapWidth, fontSize, font);
                currentLine = new StringBuilder(word);
                context.getContentStream().newLineAtOffset(0, -leading);
                y -= leading;
                context.setCurrentY(y);
            } else {
                currentLine.append(currentLine.length() == 0 ? "" : " ").append(word);
            }
        }

        if (currentLine.length() > 0) {
            printLine(context, currentLine.toString(), alignment, wrapWidth, fontSize, font);
        }

        context.getContentStream().endText();
    }

    private void printLine(PDFContext context, String text, String alignment, float boxWidth, float fontSize, PDFont font) throws IOException {
        float textWidth = (font.getStringWidth(text) / 1000f) * fontSize;
        float xOffset = 0;

        if (boxWidth > 0) {
            if ("center".equals(alignment)) {
                xOffset = (boxWidth - textWidth) / 2;
            } else if ("right".equals(alignment)) {
                xOffset = boxWidth - textWidth;
            }
        }

        if (xOffset != 0) {
            context.getContentStream().newLineAtOffset(xOffset, 0);
            context.getContentStream().showText(text);
            context.getContentStream().newLineAtOffset(-xOffset, 0);
        } else {
            context.getContentStream().showText(text);
        }
    }
}