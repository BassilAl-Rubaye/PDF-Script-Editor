package PDFEditor;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.nio.file.Files;
import java.util.Properties;

public class ScriptEditor extends JFrame {

    private static final long serialVersionUID = 1L;
	private final JTextArea textArea;
    private final Properties config;
    private File currentFile; // Zum Merken der aktuell offenen Datei

    public ScriptEditor() {
        super("PDF Script Editor - IP1");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLayout(new BorderLayout());

        // 1. Config laden
        config = new Properties();
        try (FileInputStream in = new FileInputStream("config.properties")) {
            config.load(in);
        } catch (IOException e) {
            // Keine Config da -> Default-Werte nutzen (leer = System Default)
            config.setProperty("pdfViewer", "");
        }

        // 2. Editor Bereich
        textArea = new JTextArea();
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        textArea.setTabSize(4);
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        // 3. Toolbar
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);

        JButton btnLoad = new JButton("Laden");
        JButton btnSave = new JButton("Speichern");
        JButton btnRun = new JButton("▶ Ausführen & Anzeigen");
        btnRun.setFont(btnRun.getFont().deriveFont(Font.BOLD));
        btnRun.setForeground(new Color(0, 150, 0));

        toolBar.add(btnLoad);
        toolBar.add(btnSave);
        toolBar.addSeparator();
        toolBar.add(btnRun);

        add(toolBar, BorderLayout.NORTH);

        // 4. Events
        btnLoad.addActionListener(e -> loadAction());
        btnSave.addActionListener(e -> saveAction());
        btnRun.addActionListener(e -> runAction());

        // Fenster zentrieren
        setLocationRelativeTo(null);
    }

    private void runAction() {
        String script = textArea.getText();
        if (script.trim().isEmpty()) return;

        try {
            // Parser instanziieren und ausführen
            ScriptParser parser = new ScriptParser();
            parser.executeScript(script);

            // Output Pfad holen
            String pdfPath = parser.getContext().getOutputPath();

            if (pdfPath != null) {
                File pdfFile = new File(pdfPath);
                if (pdfFile.exists()) {
                    openPdf(pdfFile);
                } else {
                    JOptionPane.showMessageDialog(this, "PDF wurde nicht erstellt (Datei nicht gefunden).");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Skript ausgeführt, aber kein 'output' Befehl gefunden.");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Fehler bei der Ausführung:\n" + ex.getMessage(), "Fehler", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("deprecation")
	private void openPdf(File pdfFile) {
        String viewerCommand = config.getProperty("pdfViewer");

        try {
            if (viewerCommand != null && !viewerCommand.isBlank()) {
                // Externes Kommando nutzen (z.B. "acroread")
                Runtime.getRuntime().exec(viewerCommand + " " + pdfFile.getAbsolutePath());
            } else {
                // System Standard nutzen
                if (Desktop.isDesktopSupported()) {
                    Desktop.getDesktop().open(pdfFile);
                } else {
                    JOptionPane.showMessageDialog(this, "Kein PDF Viewer konfiguriert und Desktop-Integration nicht verfügbar.");
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Konnte PDF nicht öffnen:\n" + e.getMessage());
        }
    }

    private void loadAction() {
        JFileChooser chooser = new JFileChooser(".");
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            currentFile = chooser.getSelectedFile();
            try {
                String content = Files.readString(currentFile.toPath());
                textArea.setText(content);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Fehler beim Lesen: " + e.getMessage());
            }
        }
    }

    private void saveAction() {
        if (currentFile == null) {
            JFileChooser chooser = new JFileChooser(".");
            if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                currentFile = chooser.getSelectedFile();
            } else {
                return;
            }
        }
        try {
            Files.writeString(currentFile.toPath(), textArea.getText());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Fehler beim Speichern: " + e.getMessage());
        }
    }
}