package PDFEditor;

import java.awt.Color;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.List;

import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class CmdTable implements Command {

    @Override
    public void execute(PDFContext context, String[] args) throws IOException {
        int cols = 1;
        int rows = 1;
        String rawWidths = "";
        String rawHeights = "";
        Color bgColor = Color.WHITE;
        Color lineColor = Color.BLACK;
        float thickness = 2.0f;

        for (int i = 0; i < args.length; i++) {
            String arg = args[i];
            if (arg.equals("columns") && i + 1 < args.length) cols = Integer.parseInt(args[++i]);
            else if (arg.equals("rows") && i + 1 < args.length) rows = Integer.parseInt(args[++i]);
            else if (arg.equals("width") && i + 1 < args.length) rawWidths = args[++i];
            else if (arg.equals("height") && i + 1 < args.length) rawHeights = args[++i];
            else if (arg.equals("lines") && i + 1 < args.length) lineColor = parseColor(args[++i]);
            else if (arg.equals("background") && i + 1 < args.length) bgColor = parseColor(args[++i]);
            else if (arg.equals("thickness") && i + 1 < args.length) thickness = Float.parseFloat(args[++i]);
        }

        float startX = (context.getCurrentX() < 50) ? 50 : context.getCurrentX();

        // FIX 1: Tabelle etwas runterziehen (Margin Top), damit sie nicht im Text darüber hängt
        float startY = context.getCurrentY() - 15;

        TableDefinition table = new TableDefinition(cols, rows, startX, startY);
        table.backgroundColor = bgColor;
        table.lineColor = lineColor;
        table.lineThickness = thickness;

        float availableWidth = context.getCurrentPage().getMediaBox().getWidth() - (startX * 2);
        parseDimensions(rawWidths, cols, availableWidth, table.colWidths);
        parseDimensions(rawHeights, rows, 500, table.rowHeights);

        table.calculateLayout(context.getCurrentPage().getMediaBox().getWidth());
        context.setCurrentTable(table);

        drawTable(context, table);

        // FIX 2: Den Cursor unter die Tabelle setzen für nachfolgende Befehle
        float totalHeight = 0;
        for(float h : table.rowHeights) totalHeight += h;
        context.setCurrentY(startY - totalHeight - 20);
    }

    private void parseDimensions(String raw, int count, float availableTotal, List<Float> targetList) {
        if (raw.isEmpty()) return;
        String[] parts = raw.split(",");
        float usedSum = 0;
        int starCount = 0;
        for (int i = 0; i < count; i++) {
            String valStr = (i < parts.length) ? parts[i] : parts[parts.length - 1];
            if (valStr.endsWith("*")) {
                starCount++;
                targetList.add(-1f);
            } else {
                float val = Float.parseFloat(valStr);
                targetList.add(val);
                usedSum += val;
            }
        }
        if (starCount > 0) {
            float remaining = availableTotal - usedSum;
            float starValue = (remaining > 0) ? remaining / starCount : 0;
            for (int i = 0; i < targetList.size(); i++) {
                if (targetList.get(i) == -1f) targetList.set(i, starValue);
            }
        }
    }

    private void drawTable(PDFContext context, TableDefinition table) throws IOException {
    	PDPageContentStream cs = context.getContentStream();
        if (!table.backgroundColor.equals(Color.WHITE)) {
            cs.setNonStrokingColor(table.backgroundColor);
            for (int r = 0; r < table.rows; r++) {
                for (int c = 0; c < table.cols; c++) {
                    cs.addRect(table.cellX[r][c], table.cellY[r][c] - table.rowHeights.get(r), table.colWidths.get(c), table.rowHeights.get(r));
                    cs.fill();
                }
            }
        }
        cs.setStrokingColor(table.lineColor);
        cs.setLineWidth(table.lineThickness);
        for (int r = 0; r < table.rows; r++) {
            for (int c = 0; c < table.cols; c++) {
                cs.addRect(table.cellX[r][c], table.cellY[r][c] - table.rowHeights.get(r), table.colWidths.get(c), table.rowHeights.get(r));
                cs.stroke();
            }
        }
        cs.setNonStrokingColor(context.getCurrentColor());
    }

    private Color parseColor(String colorStr) {
        try {
            if (colorStr.startsWith("#")) return new Color(Integer.parseInt(colorStr.substring(1), 16));
            if (colorStr.startsWith("0x")) return new Color(Integer.parseInt(colorStr.substring(2), 16));
            Field field = Color.class.getField(colorStr.toUpperCase());
            return (Color) field.get(null);
        } catch (Exception e) { return Color.BLACK; }
    }
}