package PDFEditor;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class TableDefinition {
    public int cols;
    public int rows;
    public List<Float> colWidths = new ArrayList<>();
    public List<Float> rowHeights = new ArrayList<>();
    public float startX;
    public float startY;
    public float[][] cellX;
    public float[][] cellY;

    public Color lineColor = Color.BLACK;
    public Color backgroundColor = Color.WHITE;
    public float lineThickness = 2.0f;

    public TableDefinition(int cols, int rows, float startX, float startY) {
        this.cols = cols;
        this.rows = rows;
        this.startX = startX;
        this.startY = startY;
        this.cellX = new float[rows][cols];
        this.cellY = new float[rows][cols];
    }

    public void calculateLayout(float pageWidth) {
        if (colWidths.isEmpty()) {
            float defaultW = (pageWidth - 2 * startX) / cols;
            for (int i = 0; i < cols; i++) colWidths.add(defaultW);
        }
        if (rowHeights.isEmpty()) {
            for (int i = 0; i < rows; i++) rowHeights.add(20f);
        }

        float currentY = startY;
        for (int r = 0; r < rows; r++) {
            float currentX = startX;
            float height = (r < rowHeights.size()) ? rowHeights.get(r) : 20f;
            for (int c = 0; c < cols; c++) {
                cellX[r][c] = currentX;
                cellY[r][c] = currentY;
                float width = (c < colWidths.size()) ? colWidths.get(c) : 0;
                currentX += width;
            }
            currentY -= height;
        }
    }
}