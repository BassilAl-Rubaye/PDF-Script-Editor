package PDFEditor;

import org.apache.pdfbox.pdmodel.PDPageContentStream;
import java.io.IOException;

public class CmdSymbol implements Command {

    @Override
    public void execute(PDFContext context, String[] args) throws IOException {
        float x = context.getCurrentX();
        float y = context.getCurrentY();
        String type = "bullet"; // default

        for (int i = 0; i < args.length; i++) {
            String arg = args[i];

            if (arg.startsWith("@")) {
                String coordString;
                if (arg.equals("@") && i + 1 < args.length) {
                    coordString = args[++i];
                } else {
                    coordString = arg.substring(1);
                }
                String[] parts = coordString.split(",");
                if (parts.length == 2) {
                    try {
                        x = Float.parseFloat(parts[0]);
                        y = Float.parseFloat(parts[1]);
                    } catch (Exception e) {}
                }
            } else {
                // Wenn es kein @ ist, ist es der Typ (bullet, dash)
                type = arg.toLowerCase();
            }
        }

        PDPageContentStream cs = context.getContentStream();
        cs.setNonStrokingColor(context.getCurrentColor());
        cs.setStrokingColor(context.getCurrentColor());

        if (type.equals("bullet")) {
            // Kreis zeichnen (eigentlich nähert PDFBox das mit Kurven an)
            // Wir malen einen kleinen gefüllten Punkt.
            // x,y ist der Mittelpunkt, r ist der Radius
            float r = 3;
            final float k = 0.552284749831f;
            cs.moveTo(x - r, y);
            cs.curveTo(x - r, y + k * r, x - k * r, y + r, x, y + r);
            cs.curveTo(x + k * r, y + r, x + r, y + k * r, x + r, y);
            cs.curveTo(x + r, y - k * r, x + k * r, y - r, x, y - r);
            cs.curveTo(x - k * r, y - r, x - r, y - k * r, x - r, y);
            cs.fill();

        } else if (type.equals("dash")) {
            // Ein Strich
            cs.setLineWidth(1.5f);
            cs.moveTo(x, y + 2); // Etwas höher als die Baseline
            cs.lineTo(x + 10, y + 2);
            cs.stroke();
        } else {
            // Falls unbekannt, werfen wir jetzt einen Fehler laut Lastenheft
            throw new IOException("Unbekanntes Symbol: " + type);
        }
    }
}


