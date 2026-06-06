package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Arc2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import javax.swing.JPanel;

public class ChartPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private Map<String, Double> data;
    private boolean pieMode = true;

    public void setData(Map<String, Double> data) {
        this.data = data;
        repaint();
    }

    public void toggleMode() {
        pieMode = !pieMode;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int width = getWidth();
        int height = getHeight();
        g2.setColor(new Color(248, 249, 250));
        g2.fillRect(0, 0, width, height);

        if (data == null || data.isEmpty()) {
            g2.setColor(Color.DARK_GRAY);
            g2.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            String message = pieMode ? "Không có dữ liệu biểu đồ" : "Không có dữ liệu biểu đồ";
            int textWidth = g2.getFontMetrics().stringWidth(message);
            g2.drawString(message, (width - textWidth) / 2, height / 2);
            g2.dispose();
            return;
        }

        List<Entry<String, Double>> entries = new ArrayList<>(data.entrySet());
        entries.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));
        double total = entries.stream().mapToDouble(Entry::getValue).sum();

        if (pieMode) {
            int size = Math.min(width, height - 40) - 40;
            int x = (width - size) / 2;
            int y = 20;
            double startAngle = 0;
            for (int i = 0; i < entries.size(); i++) {
                Entry<String, Double> entry = entries.get(i);
                double value = entry.getValue();
                double angle = total == 0 ? 0 : value / total * 360;
                g2.setColor(getColorForIndex(i));
                Arc2D.Double slice = new Arc2D.Double(x, y, size, size, startAngle, angle, Arc2D.PIE);
                g2.fill(slice);
                startAngle += angle;
            }
            int legendX = 20;
            int legendY = size + 40;
            g2.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            for (int i = 0; i < entries.size(); i++) {
                Entry<String, Double> entry = entries.get(i);
                g2.setColor(getColorForIndex(i));
                g2.fillRect(legendX, legendY + (i * 24), 14, 14);
                g2.setColor(Color.DARK_GRAY);
                String label = String.format("%s: %.1f%%", entry.getKey(), total == 0 ? 0 : entry.getValue() / total * 100);
                g2.drawString(label, legendX + 20, legendY + 12 + (i * 24));
            }
        } else {
            int margin = 40;
            int barWidth = Math.max(24, (width - 2 * margin) / Math.max(entries.size(), 1) - 10);
            int maxBarHeight = height - 120;
            int x0 = margin;
            g2.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            for (int i = 0; i < entries.size(); i++) {
                Entry<String, Double> entry = entries.get(i);
                double value = entry.getValue();
                int barHeight = total == 0 ? 0 : (int) Math.round(value / total * maxBarHeight);
                int x = x0 + i * (barWidth + 10);
                int y = height - barHeight - 60;
                g2.setColor(getColorForIndex(i));
                Rectangle2D bar = new Rectangle2D.Double(x, y, barWidth, barHeight);
                g2.fill(bar);
                g2.setColor(Color.DARK_GRAY);
                String label = entry.getKey();
                int labelWidth = g2.getFontMetrics().stringWidth(label);
                g2.drawString(label, x + Math.max(0, (barWidth - labelWidth) / 2), height - 40);
                String valueLabel = String.format("%.0f", value);
                int valueWidth = g2.getFontMetrics().stringWidth(valueLabel);
                g2.drawString(valueLabel, x + Math.max(0, (barWidth - valueWidth) / 2), y - 8);
            }
        }

        g2.dispose();
    }

    private Color getColorForIndex(int index) {
        Color[] palette = new Color[] {
            new Color(77, 175, 124),
            new Color(228, 26, 28),
            new Color(55, 126, 184),
            new Color(152, 78, 163),
            new Color(255, 127, 0),
            new Color(255, 255, 51),
            new Color(166, 86, 40),
            new Color(247, 129, 191)
        };
        return palette[index % palette.length];
    }
}
