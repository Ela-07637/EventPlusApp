import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Map;

/**
 * UI CHART COMPONENT CLASS
 * Separated Java2D Grouped Bar Chart from EventPlusApp.
 */
public class CategoryBarChartPanel extends JPanel {
    private Map<String, EventAnalyticsService.CategoryStats> statsMap;

    public CategoryBarChartPanel() {
        setBackground(ThemeStyle.PURE_WHITE);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeStyle.BORDER_ROSE, 1),
                new EmptyBorder(12, 14, 12, 14)
        ));
    }

    public void setData(Map<String, EventAnalyticsService.CategoryStats> map) {
        this.statsMap = map;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        g2.setFont(new Font("SansSerif", Font.BOLD, 11));
        g2.setColor(ThemeStyle.BURGUNDY_PRIMARY);
        g2.drawString("◈ REVENUE VS. DIRECT COST BY CATEGORY", 14, 22);

        drawLegendItem(g2, w - 215, 13, ThemeStyle.BURGUNDY_PRIMARY, "Budget");
        drawLegendItem(g2, w - 145, 13, ThemeStyle.BURGUNDY_SOFT, "Cost");
        drawLegendItem(g2, w - 85, 13, ThemeStyle.PROFIT_GREEN, "Margin");

        int left = 56;
        int right = w - 18;
        int top = 40;
        int bottom = h - 36;
        int chartW = Math.max(10, right - left);
        int chartH = Math.max(10, bottom - top);

        int maxVal = 100000;
        if (statsMap != null) {
            for (EventAnalyticsService.CategoryStats cs : statsMap.values()) {
                maxVal = Math.max(maxVal, Math.max(cs.revenue, cs.expenses));
            }
        }

        g2.setFont(new Font("SansSerif", Font.PLAIN, 10));
        for (int i = 0; i <= 4; i++) {
            int y = bottom - (chartH * i / 4);
            g2.setColor(new Color(242, 228, 232));
            g2.drawLine(left, y, right, y);

            int tickVal = (maxVal * i) / 4;
            g2.setColor(ThemeStyle.MUTED_TEXT);
            g2.drawString("₱" + (tickVal / 1000) + "k", 10, y + 4);
        }

        if (statsMap == null || statsMap.isEmpty()) {
            g2.dispose();
            return;
        }

        String[] shortLabels = {"Wedding", "Birthday", "Corporate", "Concert", "Gala"};
        int n = EventBase.EVENT_CATEGORIES.length;
        int groupW = chartW / n;
        int barW = Math.max(8, Math.min(18, (groupW - 22) / 3));

        for (int i = 0; i < n; i++) {
            String cat = EventBase.EVENT_CATEGORIES[i];
            EventAnalyticsService.CategoryStats cs = statsMap.get(cat);
            int groupCenterX = left + i * groupW + groupW / 2;
            int startX = groupCenterX - (barW * 3 + 6) / 2;

            if (cs != null) {
                int revH = (int) ((double) cs.revenue / maxVal * chartH);
                int expH = (int) ((double) cs.expenses / maxVal * chartH);
                int marH = (int) ((double) Math.abs(cs.margin) / maxVal * chartH);

                g2.setColor(ThemeStyle.BURGUNDY_PRIMARY);
                g2.fillRoundRect(startX, bottom - revH, barW, revH, 4, 4);

                g2.setColor(ThemeStyle.BURGUNDY_SOFT);
                g2.fillRoundRect(startX + barW + 3, bottom - expH, barW, expH, 4, 4);

                g2.setColor(cs.margin < 0 ? ThemeStyle.LOSS_RED : ThemeStyle.PROFIT_GREEN);
                g2.fillRoundRect(startX + (barW + 3) * 2, bottom - marH, barW, marH, 4, 4);
            }

            g2.setColor(ThemeStyle.CHARCOAL_TEXT);
            g2.setFont(new Font("SansSerif", Font.BOLD, 10));
            FontMetrics fm = g2.getFontMetrics();
            String lbl = shortLabels[i];
            g2.drawString(lbl, groupCenterX - fm.stringWidth(lbl) / 2, bottom + 16);
        }

        g2.dispose();
    }

    private void drawLegendItem(Graphics2D g2, int x, int y, Color col, String text) {
        g2.setColor(col);
        g2.fillRoundRect(x, y, 9, 9, 3, 3);
        g2.setColor(ThemeStyle.MUTED_TEXT);
        g2.setFont(new Font("SansSerif", Font.PLAIN, 10));
        g2.drawString(text, x + 13, y + 9);
    }
}
