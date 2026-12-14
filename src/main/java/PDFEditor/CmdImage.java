package PDFEditor;

import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import java.io.File;
import java.io.IOException;

public class CmdImage implements Command {

    @Override
    public void execute(PDFContext context, String[] args) throws IOException {
        String filename = "";
        float x = context.getCurrentX();
        float y = context.getCurrentY();
        float width = -1;
        float height = -1;

        for (int i = 0; i < args.length; i++) {
            String arg = args[i];

            if (arg.startsWith("@")) {
                String[] parts = arg.substring(1).split(",");
                if (parts.length == 2) {
                    x = Float.parseFloat(parts[0]);
                    y = Float.parseFloat(parts[1]);
                }
            } else if (arg.equals("size") && i + 1 < args.length) {
                // Wir erwarten "w,h" oder zwei Argumente? Das Lastenheft sagt "size x,y"
                String sizeArg = args[++i];
                String[] dims = sizeArg.split(",");
                if (dims.length == 2) {
                    width = Float.parseFloat(dims[0]);
                    height = Float.parseFloat(dims[1]);
                }
            } else {
                filename = arg.replace("\"", "");
            }
        }

        if (filename.isEmpty()) return;

        File imgFile = new File(filename);
        if (!imgFile.exists()) {
            System.err.println("Warnung: Bild nicht gefunden: " + filename);
            return;
        }

        // Bild laden
        PDImageXObject pdImage = PDImageXObject.createFromFile(filename, context.getDocument());

        // Wenn keine Größe angegeben, Originalgröße nehmen
        if (width < 0) width = pdImage.getWidth();
        if (height < 0) height = pdImage.getHeight();

        // Achtung: PDFBox zeichnet Bilder von unten nach oben.
        // Wenn y die "obere" Kante sein soll (wie bei Text üblich in diesem Kontext),
        // müssen wir height abziehen.
        context.getContentStream().drawImage(pdImage, x, y - height, width, height);

        System.out.println("Bild gezeichnet: " + filename);
    }
}