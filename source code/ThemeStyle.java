import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * UTILITY / STYLING CLASS
 * Contains shared color palette, fonts, and Swing UI helper methods.
 */
public class ThemeStyle {

    public static final Color PURE_WHITE       = new Color(255, 255, 255);
    public static final Color SOFT_BLUSH       = new Color(253, 248, 249);
    public static final Color BURGUNDY_PRIMARY = new Color(128, 24, 48);
    public static final Color BURGUNDY_HOVER   = new Color(156, 32, 61);
    public static final Color BURGUNDY_SOFT    = new Color(196, 139, 152);
    public static final Color BORDER_ROSE      = new Color(224, 194, 202);
    public static final Color CHARCOAL_TEXT    = new Color(42, 8, 16);
    public static final Color MUTED_TEXT       = new Color(110, 71, 82);
    public static final Color GOLD_ACCENT      = new Color(212, 163, 78);
    public static final Color GOLD_LIGHT       = new Color(247, 215, 148);
    public static final Color PROFIT_GREEN     = new Color(21, 128, 61);
    public static final Color LOSS_RED         = new Color(185, 28, 28);

    public static final String HEX_BURGUNDY = "#801830";
    public static final String HEX_CHARCOAL = "#2A0810";
    public static final String HEX_MUTED    = "#6E4752";
    public static final String HEX_GREEN    = "#15803D";
    public static final String HEX_RED      = "#B91C1C";

    public static void stylePrimaryButton(JButton btn) {
        btn.setBackground(BURGUNDY_PRIMARY);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setBorder(new EmptyBorder(10, 18, 10, 18));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(BURGUNDY_HOVER);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(BURGUNDY_PRIMARY);
            }
        });
    }

    public static void styleSecondaryButton(JButton btn) {
        btn.setBackground(PURE_WHITE);
        btn.setForeground(BURGUNDY_PRIMARY);
        btn.setOpaque(true);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BURGUNDY_PRIMARY, 1),
                new EmptyBorder(9, 16, 9, 16)
        ));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(SOFT_BLUSH);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(PURE_WHITE);
            }
        });
    }

    public static void styleInput(JComponent field) {
        field.setBackground(SOFT_BLUSH);
        field.setForeground(CHARCOAL_TEXT);
        field.setOpaque(true);
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_ROSE, 1),
                new EmptyBorder(6, 10, 6, 10)
        ));

        if (field instanceof JTextField) {
            ((JTextField) field).setCaretColor(BURGUNDY_PRIMARY);
        } else if (field instanceof JComboBox) {
            JComboBox<?> cb = (JComboBox<?>) field;
            cb.setRenderer(new DefaultListCellRenderer() {
                @Override
                public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                              boolean isSelected, boolean cellHasFocus) {
                    Component c = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                    c.setBackground(isSelected ? BURGUNDY_PRIMARY : PURE_WHITE);
                    c.setForeground(isSelected ? Color.WHITE : CHARCOAL_TEXT);
                    return c;
                }
            });
        }
    }

    public static JLabel createSectionHeader(String eyebrow, String title, String subtitle) {
        String html = "<html>"
                + "<div style='font-family:SansSerif; font-size:10px; color:" + HEX_BURGUNDY + ";'><b>✦ " + eyebrow.toUpperCase() + "</b></div>"
                + "<div style='font-family:Serif; font-size:25px; color:" + HEX_CHARCOAL + "; margin-top:2px;'><b>" + title + "</b></div>"
                + "<div style='font-family:SansSerif; font-size:11px; color:" + HEX_MUTED + "; margin-top:2px;'>" + subtitle + "</div>"
                + "</html>";
        return new JLabel(html);
    }

    public static void addFormField(JPanel parent, String label, JComponent field) {
        JLabel l = new JLabel("<html><span style='color:" + HEX_CHARCOAL + "; font-size:11px;'><b>" + label + "</b></span></html>");
        parent.add(l);
        parent.add(field);
    }

    public static JPanel createStatCard(String labelStr, JLabel valLabel, JLabel subLabel) {
        JPanel card = new JPanel(new BorderLayout(0, 6));
        card.setBackground(PURE_WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(4, 1, 1, 1, BURGUNDY_PRIMARY),
                new EmptyBorder(14, 16, 14, 16)
        ));

        JLabel header = new JLabel("<html><div style='font-family:SansSerif; font-size:10px; color:" + HEX_BURGUNDY + ";'><b>"
                + labelStr.toUpperCase() + "</b></div></html>");

        valLabel.setFont(new Font("Serif", Font.BOLD, 28));
        valLabel.setForeground(CHARCOAL_TEXT);

        subLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        subLabel.setForeground(MUTED_TEXT);

        card.add(header, BorderLayout.NORTH);
        card.add(valLabel, BorderLayout.CENTER);
        card.add(subLabel, BorderLayout.SOUTH);
        return card;
    }
}
