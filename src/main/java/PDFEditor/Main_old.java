
package PDFEditor;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import static org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName;

import java.io.File;
import java.io.IOException;

public class Main_old {
    public static final String FILE_NAME =
            "/tank/home/heusch/SWP/Private/A_122_PdfForm/Oerkel.pdf"; // Pfad muss noch verändert werden

    // Lorem Ipsum
    public static final String TEXT = """
        Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam \
        nonumy eirmod tempor invidunt ut labore et dolore magna aliquyam \
        erat, sed diam voluptua. At vero eos et accusam et justo duo dolores \
        et ea rebum. Stet clita kasd gubergren, no sea takimata sanctus est \
        Lorem ipsum dolor sit amet. Lorem ipsum dolor sit amet, consetetur \
        sadipscing elitr, sed diam nonumy eirmod tempor invidunt ut labore et \
        dolore magna aliquyam erat, sed diam voluptua. At vero eos et accusam \
        et justo duo dolores et ea rebum. Stet clita kasd gubergren, no sea \
        takimata sanctus est Lorem ipsum dolor sit amet. Lorem ipsum dolor \
        sit amet, consetetur sadipscing elitr, sed diam nonumy eirmod tempor \
        invidunt ut labore et dolore magna aliquyam erat, sed diam voluptua. \
        At vero eos et accusam et justo duo dolores et ea rebum. Stet clita \
        kasd gubergren, no sea takimata sanctus est Lorem ipsum dolor sit \
        amet.
        Duis autem vel eum iriure dolor in hendrerit in vulputate velit esse \
        molestie consequat, vel illum dolore eu feugiat nulla facilisis at \
        vero eros et accumsan et iusto odio dignissim qui blandit praesent \
        luptatum zzril delenit augue duis dolore te feugait nulla facilisi. \
        Lorem ipsum dolor sit amet, consectetuer adipiscing elit, sed diam \
        nonummy nibh euismod tincidunt ut laoreet dolore magna aliquam erat \
        volutpat.
        Ut wisi enim ad minim veniam, quis nostrud exerci tation ullamcorper \
        suscipit lobortis nisl ut aliquip ex ea commodo consequat. Duis autem \
        vel eum iriure dolor in hendrerit in vulputate velit esse molestie \
        consequat, vel illum dolore eu feugiat nulla facilisis at vero eros \
        et accumsan et iusto odio dignissim qui blandit praesent luptatum \
        zzril delenit augue duis dolore te feugait nulla facilisi. Nam liber \
        tempor cum soluta nobis eleifend option congue nihil imperdiet doming \
        id quod mazim placerat facer possim assum. Lorem ipsum dolor sit \
        amet, consectetuer adipiscing elit, sed diam nonummy nibh euismod \
        tincidunt ut laoreet dolore magna aliquam erat volutpat. Ut wisi enim \
        ad minim veniam, quis nostrud exerci tation ullamcorper suscipit \
        lobortis nisl ut aliquip ex ea commodo consequat. Duis autem vel eum \
        iriure dolor in hendrerit in vulputate velit esse molestie consequat, \
        vel illum dolore eu feugiat nulla facilisis.  At vero eos et accusam \
        et justo duo dolores et ea rebum. Stet clita kasd gubergren, no sea \
        takimata sanctus est Lorem ipsum dolor sit amet. Lorem ipsum dolor \
        sit amet, consetetur sadipscing elitr, sed diam nonumy eirmod tempor \
        invidunt ut labore et dolore magna aliquyam erat, sed diam voluptua. \
        At vero eos et accusam et justo duo dolores et ea rebum. Stet clita \
        kasd gubergren, no sea takimata sanctus est Lorem ipsum dolor sit \
        amet. Lorem ipsum dolor sit amet, consetetur sadipscing elitr, At \
        accusam aliquyam diam diam dolore dolores duo eirmod eos erat, et \
        nonumy sed tempor et et invidunt justo labore Stet clita ea et \
        gubergren, kasd magna no rebum. sanctus sea sed takimata ut vero \
        voluptua. est Lorem ipsum dolor sit amet. Lorem ipsum dolor sit amet, \
        consetetur sadipscing elitr, sed diam nonumy eirmod tempor invidunt \
        ut labore et dolore magna aliquyam erat. Consetetur sadipscing elitr, \
        sed diam nonumy eirmod tempor invidunt ut labore et dolore magna \
        aliquyam erat, sed diam voluptua. At vero eos et accusam et justo duo \
        dolores et ea rebum. Stet clita kasd gubergren, no sea takimata \
        sanctus est Lorem ipsum dolor sit amet. Lorem ipsum dolor sit amet, \
        consetetur sadipscing elitr, sed diam nonumy eirmod tempor invidunt \
        ut labore et dolore magna aliquyam erat, sed diam voluptua. At vero \
        eos et accusam et justo duo dolores et ea rebum. Stet clita kasd \
        gubergren, no sea takimata sanctus est Lorem ipsum dolor sit amet. \
        Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam \
        nonumy eirmod tempor invidunt ut labore et dolore magna aliquyam \
        erat, sed diam voluptua. At vero eos et accusam et justo duo dolores \
        et ea rebum. Stet clita kasd gubergren, no sea takimata \
        sanctus.
        Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam \
        nonumy eirmod tempor invidunt ut labore et dolore magna aliquyam \
        erat, sed diam voluptua. At vero eos et accusam et justo duo dolores \
        et ea rebum. Stet clita kasd gubergren, no sea takimata sanctus est \
        Lorem ipsum dolor sit amet. Lorem ipsum dolor sit amet, consetetur \
        sadipscing elitr, sed diam nonumy eirmod tempor invidunt ut labore et \
        dolore magna aliquyam erat, sed diam voluptua. At vero eos et accusam \
        et justo duo dolores et ea rebum. Stet clita kasd gubergren, no sea \
        takimata sanctus est Lorem ipsum dolor sit amet. Lorem ipsum dolor \
        sit amet, consetetur sadipscing elitr, sed diam nonumy eirmod tempor \
        invidunt ut labore et dolore magna aliquyam erat, sed diam voluptua. \
        At vero eos et accusam et justo duo dolores et ea rebum. Stet clita \
        kasd gubergren, no sea takimata sanctus est Lorem ipsum dolor sit \
        amet.
        Duis autem vel eum iriure dolor in hendrerit in vulputate velit esse \
        molestie consequat, vel illum dolore eu feugiat nulla facilisis at \
        vero eros et accumsan et iusto odio dignissim qui blandit praesent \
        luptatum zzril delenit augue duis dolore te feugait nulla facilisi. \
        Lorem ipsum dolor sit amet, consectetuer adipiscing elit, sed diam \
        nonummy nibh euismod tincidunt ut laoreet dolore magna aliquam erat \
        volutpat.
        Ut wisi enim ad minim veniam, quis nostrud exerci tation ullamcorper \
        suscipit lobortis nisl ut aliquip ex ea commodo consequat. Duis autem \
        vel eum iriure dolor in hendrerit in vulputate velit esse molestie \
        consequat, vel illum dolore eu feugiat nulla facilisis at vero eros \
        et accumsan et iusto odio dignissim qui blandit praesent luptatum \
        zzril delenit augue duis dolore te feugait nulla facilisi. Nam liber \
        tempor cum soluta nobis eleifend option congue nihil imperdiet doming \
        id quod mazim placerat facer possim assum. Lorem ipsum dolor sit \
        amet, consectetuer adipiscing elit, sed diam nonummy nibh euismod \
        tincidunt ut laoreet dolore magna aliquam erat volutpat. Ut wisi enim \
        ad minim veniam, quis nostrud exerci tation ullamcorper suscipit \
        lobortis nisl ut aliquip ex ea commodo consequat. Duis autem vel eum \
        iriure dolor in hendrerit in vulputate velit esse molestie consequat, \
        vel illum dolore eu feugiat nulla facilisis.  At vero eos et accusam \
        et justo duo dolores et ea rebum. Stet clita kasd gubergren, no sea \
        takimata sanctus est Lorem ipsum dolor sit amet. Lorem ipsum dolor \
        sit amet, consetetur sadipscing elitr, sed diam nonumy eirmod tempor \
        invidunt ut labore et dolore magna aliquyam erat, sed diam voluptua. \
        At vero eos et accusam et justo duo dolores et ea rebum. Stet clita \
        kasd gubergren, no sea takimata sanctus est Lorem ipsum dolor sit \
        amet. Lorem ipsum dolor sit amet, consetetur sadipscing elitr, At \
        accusam aliquyam diam diam dolore dolores duo eirmod eos erat, et \
        nonumy sed tempor et et invidunt justo labore Stet clita ea et \
        gubergren, kasd magna no rebum. sanctus sea sed takimata ut vero \
        voluptua. est Lorem ipsum dolor sit amet. Lorem ipsum dolor sit amet, \
        consetetur sadipscing elitr, sed diam nonumy eirmod tempor invidunt \
        ut labore et dolore magna aliquyam erat. Consetetur sadipscing elitr, \
        sed diam nonumy eirmod tempor invidunt ut labore et dolore magna \
        aliquyam erat, sed diam voluptua. At vero eos et accusam et justo duo \
        dolores et ea rebum. Stet clita kasd gubergren, no sea takimata \
        sanctus est Lorem ipsum dolor sit amet. Lorem ipsum dolor sit amet, \
        consetetur sadipscing elitr, sed diam nonumy eirmod tempor invidunt \
        ut labore et dolore magna aliquyam erat, sed diam voluptua. At vero \
        eos et accusam et justo duo dolores et ea rebum. Stet clita kasd \
        gubergren, no sea takimata sanctus est Lorem ipsum dolor sit amet. \
        Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam \
        nonumy eirmod tempor invidunt ut labore et dolore magna aliquyam \
        erat, sed diam voluptua. At vero eos et accusam et justo duo dolores \
        et ea rebum. Stet clita kasd gubergren, no sea takimata \
        sanctus.
        Lorem ipsum dolor sit amet, consetetur sadipscing elitr, sed diam \
        nonumy eirmod tempor invidunt ut labore et dolore magna aliquyam \
        erat, sed diam voluptua. At vero eos et accusam et justo duo dolores \
        et ea rebum. Stet clita kasd gubergren, no sea takimata sanctus est \
        Lorem ipsum dolor sit amet. Lorem ipsum dolor sit amet, consetetur \
        sadipscing elitr, sed diam nonumy eirmod tempor invidunt ut labore et \
        dolore magna aliquyam erat, sed diam voluptua. At vero eos et accusam \
        et justo duo dolores et ea rebum. Stet clita kasd gubergren, no sea \
        takimata sanctus est Lorem ipsum dolor sit amet. Lorem ipsum dolor \
        sit amet, consetetur sadipscing elitr, sed diam nonumy eirmod tempor \
        invidunt ut labore et dolore magna aliquyam erat, sed diam voluptua. \
        At vero eos et accusam et justo duo dolores et ea rebum. Stet clita \
        kasd gubergren, no sea takimata sanctus est Lorem ipsum dolor sit \
        amet.
        Duis autem vel eum iriure dolor in hendrerit in vulputate velit esse \
        molestie consequat, vel illum dolore eu feugiat nulla facilisis at \
        vero eros et accumsan et iusto odio dignissim qui blandit praesent \
        luptatum zzril delenit augue duis dolore te feugait nulla facilisi. \
        Lorem ipsum...\n""";

    public static void main(String [] args) throws IOException {
        for( String line: TEXT.split("\n") ) {
            StringBuilder buf = new StringBuilder(line);
            buf.append("\\n");

            for( int len=Math.min(70, buf.length()); len>0; len-- ) {
                if ( buf.length() < 50 ) {
                    print("\""+buf+ "\"" );
                    buf.delete(0, buf.length());
                    break;
                } else if ( buf.charAt(len)==' ' ) {
                    String part = buf.substring(0, len+1);
                    print("\""+part + "\"" );
                    buf.delete(0, len+1);
                    len=Math.min(70, buf.length()-1);
                }
            }
        }
        System.exit(0);
        File file = new File(FILE_NAME);
        if ( file.exists()) {
            file.delete();
        }
        PDDocument document = new PDDocument();
        PDPage page = new PDPage(PDRectangle.A4);
        PDRectangle rect = page.getMediaBox();
        PDPageContentStream contentStream = new PDPageContentStream(document, page);
        float currentTextHeight=100;
        for (int i = 6; i < 14; i+=2) {
            contentStream.beginText();
            PDType1Font pdType1Font = new PDType1Font(FontName.COURIER);
            contentStream.setFont(pdType1Font, i);
            StringBuffer buffer = new StringBuffer(TEXT);

            int x = 0*4*(i-6)+15;
            int lastWhitespace = 0;
            int start=0;
            float lineskip = 4.0f/3.0f*i;

            contentStream.newLineAtOffset(x, rect.getHeight()-currentTextHeight);

            for (int pos = 0; pos < buffer.length(); pos++) {
                if ( Character.isWhitespace(buffer.charAt(pos)) ) {
                    lastWhitespace=pos;
                }
                if ( getStringWidth(pdType1Font, buffer, start, pos, i) > rect.getWidth() - 3*x) {
                    contentStream.newLineAtOffset(0,-lineskip);
                    currentTextHeight+=lineskip;
                    String text = buffer.substring(start, lastWhitespace);
                    contentStream.showText(text);
                    start = lastWhitespace+1;
                    lastWhitespace = start;
                }
            }
            contentStream.newLineAtOffset(0, -lineskip);
            currentTextHeight+=lineskip;
            String text = buffer.substring(start);
            contentStream.showText(text);
            contentStream.endText();
            currentTextHeight+=lineskip;
        }
        contentStream.close();
        document.addPage(page);
        document.save(file);
        document.close();
    }

    private static void print(String text) {
        System.out.println(text.replace("\n", "\\n"));
        if ( text.contains("\n") ) {
            System.out.print("\\n");
        }
    }

    // ????
    private static float getStringWidth(PDType1Font pdType1Font, StringBuffer buffer,
                                        int start, int length, int size) throws IOException {
        return pdType1Font.getStringWidth(buffer.substring(start, length))*size/1000f ;
    }
}

