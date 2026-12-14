package PDFEditor;

import java.io.IOException;

public interface Command {

    void execute(PDFContext context, String[] args) throws IOException;

}
