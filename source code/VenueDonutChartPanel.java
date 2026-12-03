import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.Arc2D;
import java.util.Map;

/**
 * UI CHART COMPONENT CLASS
 * Separated Java2D Venue Allocation Donut Chart from EventPlusApp.
 */
public class VenueDonutChartPanel extends JPanel {
    private Map<String, Integer> venueCounts;
    private int totalBookings = 0;

    public VenueDonutChartPanel() {
        setBackground(ThemeStyle.PURE_WHITE);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeStyle.BORDER_ROSE, 1),
                new EmptyBorder(12, 14, 12, 14)
        ));
    }

    public void setData(Map<String, Integer> counts, int total) {
        this.venueCounts = counts;
        this.totalBookings = total;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setFont(new Font("SansSerif", Font.BOLD, 11));
        g2.setColor(ThemeStyle.BURGUNDY_PRIMARY);
        g2.drawString("◈ VENUE ALLOCATION & CAPACITY MIX", 14, 22);

        int diameter = Math.min(155, getHeight() - 75);
        int cx = 32;
        int cy = (getHeight() - diameter) / 2 + 10;

        Color[] sliceColors = {
                ThemeStyle.BURGUNDY_PRIMARY,
                ThemeStyle.GOLD_ACCENT,
                ThemeStyle.BURGUNDY_SOFT
        };

        if (totalBookings == 0 || venueCounts == null) {
            g2.setColor(new Color(242, 228, 232));
            g2.setStroke(new BasicStroke(22f));
            g2.draw(new Arc2D.Double(cx + 12, cy + 12, diameter - 24, diameter - 24, 0, 360, Arc2D.OPEN));
        } else {
            double startAngle = 90.0;
            for (int i = 0; i < EventBase.VENUE_NAMES.length; i++) {
                String venue = EventBase.VENUE_NAMES[i];
                int count = venueCounts.getOrDefault(venue, 0);
                double extent = -((double) count / totalBookings) * 360.0;
                g2.setColor(sliceColors[i]);
                g2.setStroke(new BasicStroke(22f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND));
                g2.draw(new Arc2D.Double(cx + 12, cy + 12, diameter - 24, diameter - 24, startAngle, extent, Arc2D.OPEN));
                startAngle += extent;
            }
        }

        g2.setColor(ThemeStyle.CHARCOAL_TEXT);
        g2.setFont(new Font("Serif", Font.BOLD, 22));
        String centerNum = String.valueOf(totalBookings);
        FontMetrics fmNum = g2.getFontMetrics();
        g2.drawString(centerNum, cx + diameter / 2 - fmNum.stringWidth(centerNum) / 2, cy + diameter / 2 + 4);

        g2.setColor(ThemeStyle.MUTED_TEXT);
        g2.setFont(new Font("SansSerif", Font.PLAIN, 9));
        String sub = "EVENTS";
        FontMetrics fmSub = g2.getFontMetrics();
        g2.drawString(sub, cx + diameter / 2 - fmSub.stringWidth(sub) / 2, cy + diameter / 2 + 17);

        int listX = cx + diameter + 24;
        int listW = Math.max(120, getWidth() - listX - 18);
        int rowY = cy + 6;

        for (int i = 0; i < EventBase.VENUE_NAMES.length; i++) {
            String venue = EventBase.VENUE_NAMES[i];
            int count = venueCounts != null ? venueCounts.getOrDefault(venue, 0) : 0;
            double pct = totalBookings > 0 ? ((double) count / totalBookings) * 100.0 : 0.0;

            g2.setColor(sliceColors[i]);
            g2.fillRoundRect(listX, rowY, 10, 10, 3, 3);

            g2.setColor(ThemeStyle.CHARCOAL_TEXT);
            g2.setFont(new Font("SansSerif", Font.BOLD, 11));
            g2.drawString(venue, listX + 16, rowY + 9);

            g2.setColor(ThemeStyle.MUTED_TEXT);
            g2.setFont(new Font("SansSerif", Font.PLAIN, 10));
            g2.drawString(String.format("%d booking%s (%.0f%%)", count, count == 1 ? "" : "s", pct), listX + 16, rowY + 23);

            g2.setColor(ThemeStyle.SOFT_BLUSH);
            g2.fillRoundRect(listX + 16, rowY + 28, listW - 16, 6, 3, 3);

            int fillW = (int) ((listW - 16) * (pct / 100.0));
            g2.setColor(sliceColors[i]);
            g2.fillRoundRect(listX + 16, rowY + 28, fillW, 6, 3, 3);

            rowY += 48;
        }

        g2.dispose();
    }
}
