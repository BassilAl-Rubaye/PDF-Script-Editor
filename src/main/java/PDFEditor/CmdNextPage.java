package PDFEditor;

import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

import java.io.IOException;

public class CmdNextPage implements Command {

    @Override
    public void execute(PDFContext context, String[] args) throws IOException {
        // 1. Alten Stream schließen
        context.closeStream();

        // 2. Neue Seite erstellen (A4)
        PDPage page = new PDPage(PDRectangle.A4);
        context.getDocument().addPage(page);
        context.setCurrentPage(page);

        // 3. Neuen ContentStream öffnen
        PDPageContentStream contentStream = new PDPageContentStream(
                context.getDocument(),
                page,
                PDPageContentStream.AppendMode.APPEND,
                true,
                false
        );
        context.setContentStream(contentStream);

        // 4. Zustand wiederherstellen
        if (context.getCurrentFont() != null) {
            contentStream.setFont(context.getCurrentFont(), context.getCurrentFontSize());
        }
        contentStream.setNonStrokingColor(context.getCurrentColor());

        context.setCurrentTable(null);

        // Cursor zurücksetzen
        float pageHeight = page.getMediaBox().getHeight();
        context.setCurrentY(pageHeight - 50);
        context.setCurrentX(50);

        contentStream.moveTo(context.getCurrentX(), context.getCurrentY());

        System.out.println("Neue Seite erstellt.");
    }
}
