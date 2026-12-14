package PDFEditor;

import org.apache.pdfbox.pdmodel.font.PDFont;
import java.awt.Color;
import java.io.IOException;
import java.lang.reflect.Field;

public class CmdFont implements Command {

    @Override
    public void execute(PDFContext context, String[] args) throws IOException {
        float size = context.getCurrentFontSize();
        boolean bold = false;
        boolean italic = false;
        Color color = context.getCurrentColor();
        String fontName = "Helvetica"; // Default, falls nichts angegeben

        for (int i = 0; i < args.length; i++) {
            String arg = args[i];

            if (arg.equals("size") && i + 1 < args.length) {
                size = Float.parseFloat(args[++i]);
            } else if (arg.equals("colour") && i + 1 < args.length) {
                color = parseColor(args[++i]);
            } else if (arg.equals("style") && i + 1 < args.length) {
                String style = args[++i].toLowerCase();
                if (style.contains("bold")) bold = true;
                if (style.contains("italic")) italic = true;
            } else {
                // Wenn es kein Keyword ist, ist es der Font-Name
                fontName = arg.replace("\"", "");
            }
        }

        // Font im Context setzen
        PDFont newFont = context.getFontByNameAndStyle(fontName, bold, italic);
        context.setCurrentFont(newFont);
        context.setCurrentFontSize(size);
        context.setCurrentColor(color);

        // Falls wir gerade schreiben, müssen wir den ContentStream updaten
        if (context.getContentStream() != null) {
            context.getContentStream().setFont(newFont, size);
            context.getContentStream().setNonStrokingColor(color);
        }
    }

    private Color parseColor(String colorStr) {
        // Hex Check (z.B. #FF0000 oder 0xFF0000)
        if (colorStr.startsWith("#") || colorStr.startsWith("0x")) {
            String hex = colorStr.startsWith("#") ? colorStr.substring(1) : colorStr.substring(2);
            try {
                return new Color(Integer.parseInt(hex, 16));
            } catch (NumberFormatException e) {
                System.err.println("Warnung: Ungültiger Hex-Code " + colorStr);
                return Color.BLACK;
            }
        }

        // Java AWT Namen Check per Reflection
        try {
            Field field = Color.class.getField(colorStr.toUpperCase());
            return (Color) field.get(null);
        } catch (Exception e) {
            // Fallback
            System.err.println("Warnung: Unbekannte Farbe '" + colorStr + "', nutze Schwarz.");
            return Color.BLACK;
        }
    }
}