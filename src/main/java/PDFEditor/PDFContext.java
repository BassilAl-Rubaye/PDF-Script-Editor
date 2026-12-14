package PDFEditor;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName;

import java.awt.Color;
import java.io.IOException;

public class PDFContext {

    private PDDocument document;
    private PDPage currentPage;
    private PDPageContentStream contentStream;

    // Aktuelle Schreibposition
    private float currentX = 50; // Default Rand
    private float currentY = 700; // Default Start oben

    // Aktuelle Einstellungen
    private PDFont currentFont;
    private float currentFontSize;
    private Color currentColor;

    // ZUSTAND FÜR TABELLEN
    private TableDefinition currentTable;

    private String outputPath;

    public PDFContext() {
        this.document = new PDDocument();

        // Default Settings
        this.currentFont = new PDType1Font(FontName.HELVETICA);
        this.currentFontSize = 12;
        this.currentColor = Color.BLACK;

        // WICHTIG: Sofort die erste Seite erstellen!
        // Sonst stürzt der erste "print"-Befehl ab, weil kein Stream da ist.
        try {
            PDPage page = new PDPage(PDRectangle.A4);
            this.document.addPage(page);
            this.currentPage = page;
            this.contentStream = new PDPageContentStream(document, page);

            // Initiale Font/Color Setzung für den Stream
            this.contentStream.setFont(currentFont, currentFontSize);
            this.contentStream.setNonStrokingColor(currentColor);

        } catch (IOException e) {
            throw new RuntimeException("Konnte initiale PDF-Seite nicht erstellen: " + e.getMessage());
        }
    }

    public void closeStream() throws IOException {
        if (this.contentStream != null) {
            this.contentStream.close();
            this.contentStream = null;
        }
    }

    // --- Getter & Setter ---

    public PDDocument getDocument() { return document; }

    public PDPage getCurrentPage() { return currentPage; }
    public void setCurrentPage(PDPage currentPage) { this.currentPage = currentPage; }

    public PDPageContentStream getContentStream() { return contentStream; }
    public void setContentStream(PDPageContentStream contentStream) { this.contentStream = contentStream; }

    public float getCurrentX() { return currentX; }
    public void setCurrentX(float currentX) { this.currentX = currentX; }

    public float getCurrentY() { return currentY; }
    public void setCurrentY(float currentY) { this.currentY = currentY; }

    public PDFont getCurrentFont() { return currentFont; }
    public void setCurrentFont(PDFont currentFont) { this.currentFont = currentFont; }

    public float getCurrentFontSize() { return currentFontSize; }
    public void setCurrentFontSize(float currentFontSize) { this.currentFontSize = currentFontSize; }

    public Color getCurrentColor() { return currentColor; }
    public void setCurrentColor(Color currentColor) { this.currentColor = currentColor; }

    public TableDefinition getCurrentTable() { return currentTable; }
    public void setCurrentTable(TableDefinition currentTable) { this.currentTable = currentTable; }

    public String getOutputPath() { return outputPath; }
    public void setOutputPath(String outputPath) { this.outputPath = outputPath; }

    /**
     * Helfer um Fonts basierend auf Name und Style zu mappen.
     */
    public PDFont getFontByNameAndStyle(String name, boolean bold, boolean italic) {
        String n = name.toLowerCase();

        if (n.contains("courier")) {
            if (bold && italic) return new PDType1Font(FontName.COURIER_BOLD_OBLIQUE);
            if (bold) return new PDType1Font(FontName.COURIER_BOLD);
            if (italic) return new PDType1Font(FontName.COURIER_OBLIQUE);
            return new PDType1Font(FontName.COURIER);
        } else if (n.contains("times")) {
            if (bold && italic) return new PDType1Font(FontName.TIMES_BOLD_ITALIC);
            if (bold) return new PDType1Font(FontName.TIMES_BOLD);
            if (italic) return new PDType1Font(FontName.TIMES_ITALIC);
            return new PDType1Font(FontName.TIMES_ROMAN);
        } else {
            // Default Helvetica
            if (bold && italic) return new PDType1Font(FontName.HELVETICA_BOLD_OBLIQUE);
            if (bold) return new PDType1Font(FontName.HELVETICA_BOLD);
            if (italic) return new PDType1Font(FontName.HELVETICA_OBLIQUE);
            return new PDType1Font(FontName.HELVETICA);
        }
    }
}