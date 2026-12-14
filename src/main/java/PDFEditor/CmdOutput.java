package PDFEditor;

import java.io.File;
import java.io.IOException;

public class CmdOutput implements Command {

    @Override
    public void execute(PDFContext context, String[] args) throws IOException {
        if (args.length < 1) {
            throw new IOException("Fehler: Das Kommando 'output' benötigt einen Dateinamen.");
        }

        // Der Dateiname ist das erste Argument (z.B. "Test.pdf")
        String filename = args[0];

        File file = new File(filename);

        // "Ist die Datei nicht löschbar ... bricht das Programm ab"
        if (file.exists()) {
            if (!file.delete()) {
                throw new IOException("Fehler: Die Datei " + filename + " konnte nicht gelöscht werden. ist sie noch geöffnet?");
            }
        }

        // Wir speichern den Pfad im Context, damit wir später am Ende speichern können.
        context.setOutputPath(filename);
        System.out.println("Output-Datei gesetzt auf: " + filename);
    }
}