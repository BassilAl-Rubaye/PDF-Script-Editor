package PDFEditor;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDCheckBox;
import org.apache.pdfbox.pdmodel.interactive.form.PDComboBox;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CmdControl implements Command {

    @Override
    public void execute(PDFContext context, String[] args) throws IOException {
        PDAcroForm acroForm = context.getDocument().getDocumentCatalog().getAcroForm();
        if (acroForm == null) {
            acroForm = new PDAcroForm(context.getDocument());
            context.getDocument().getDocumentCatalog().setAcroForm(acroForm);
            PDResources resources = new PDResources();
            resources.put(COSName.getPDFName("Helv"), new PDType1Font(Standard14Fonts.FontName.HELVETICA));
            acroForm.setDefaultResources(resources);
        }

        String type = "textbox";
        String content = "";
        float x = context.getCurrentX();
        float y = context.getCurrentY();
        float width = 100;
        float height = 20;
        String label = "Feld" + System.nanoTime();

        for (int i = 0; i < args.length; i++) {
            String arg = args[i];

            // 1. Check auf @cell (Tabelle)
            if (arg.startsWith("@cell")) {
                String coordString;
                if (arg.equals("@cell") && i + 1 < args.length) {
                    coordString = args[++i];
                } else {
                    coordString = arg.replace("@cell", "").trim();
                }

                String[] parts = coordString.split(",");
                if (parts.length == 2 && context.getCurrentTable() != null) {
                    try {
                        int c = Integer.parseInt(parts[0].trim());
                        int r = Integer.parseInt(parts[1].trim());
                        TableDefinition tab = context.getCurrentTable();
                        if (r < tab.rows && c < tab.cols) {
                            x = tab.cellX[r][c] + 2;
                            y = tab.cellY[r][c] - 22;
                            width = tab.colWidths.get(c) - 4;
                            context.setCurrentX(x);
                            context.setCurrentY(y);
                        }
                    } catch (Exception e) {}
                }
            }
            // 2. Check auf @ (Position)
            else if (arg.startsWith("@")) {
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
                        context.setCurrentX(x);
                        context.setCurrentY(y);
                    } catch(Exception e) {}
                }
            }
            // 3. Andere
            else if (arg.equals("type") && i + 1 < args.length) {
                type = args[++i];
            } else if (arg.equals("content") && i + 1 < args.length) {
                content = args[++i].replace("\"", "");
            } else if (arg.equals("width") && i + 1 < args.length) {
                width = Float.parseFloat(args[++i]);
            } else if (arg.equals("height") && i + 1 < args.length) {
                height = Float.parseFloat(args[++i]);
            } else if (arg.equals("radio") && i + 1 < args.length) {
                type = "radio";
                content = args[++i];
            } else if (arg.equals("option")) {
                type = "option";
            }
        }

        PDPage page = context.getCurrentPage();

        if (type.equals("textbox")) {
            PDTextField textBox = new PDTextField(acroForm);
            textBox.setPartialName(label);
            textBox.setDefaultAppearance("/Helv 12 Tf 0 g");
            acroForm.getFields().add(textBox);
            PDAnnotationWidget widget = textBox.getWidgets().get(0);
            widget.setRectangle(new PDRectangle(x, y, width, height));
            widget.setPage(page);
            page.getAnnotations().add(widget);
            textBox.setValue(content);

        } else if (type.equals("option")) {
            PDCheckBox checkBox = new PDCheckBox(acroForm);
            checkBox.setPartialName(label);
            acroForm.getFields().add(checkBox);
            PDAnnotationWidget widget = checkBox.getWidgets().get(0);
            widget.setRectangle(new PDRectangle(x, y, 15, 15));
            widget.setPage(page);
            page.getAnnotations().add(widget);
            if (content.equalsIgnoreCase("true") || content.equalsIgnoreCase("checked")) {
                checkBox.check();
            }

        } else if (type.equals("dropdown")) {
            PDComboBox comboBox = new PDComboBox(acroForm);
            comboBox.setPartialName(label);
            comboBox.setDefaultAppearance("/Helv 12 Tf 0 g");
            acroForm.getFields().add(comboBox);
            PDAnnotationWidget widget = comboBox.getWidgets().get(0);
            widget.setRectangle(new PDRectangle(x, y, width, height));
            widget.setPage(page);
            page.getAnnotations().add(widget);
            List<String> options = new ArrayList<>();
            for(String s : content.split(";")) options.add(s.trim());
            comboBox.setOptions(options);
        }
    }
}