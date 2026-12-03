/**
 * CHILD CLASS (Subclass of EventBase)
 * Extends EventBase by adding budget tracking, direct expense formulas,
 * net margin calculation, and HTML pass generation.
 */
public class EventBooking extends EventBase {
    private final int budget;

    public EventBooking(String id, String title, String type, String customerName,
                        String adminName, String date, String time, String duration,
                        int guests, int budget) {
        super(id, title, type, customerName, adminName, date, time, duration, guests);
        this.budget = budget;
    }

    public static int getVenueCost(int guests) {
        if (guests <= 250) return 30000;
        if (guests <= 500) return 50000;
        return 80000;
    }

    public static String getRecommendedPackage(int budget) {
        if (budget >= 300000) return "Diamond Bespoke VIP";
        if (budget >= 150000) return "Rose Gold Elegance";
        return "Blush Petite Setup";
    }

    public static int calculateTotalExpenses(int guests) {
        return (500 * guests) + getVenueCost(guests) + 30000;
    }

    public static int calculateMargin(int budget, int guests) {
        return budget - calculateTotalExpenses(guests);
    }

    public static double calculateMarginPercent(int budget, int guests) {
        if (budget <= 0) return 0.0;
        return ((double) calculateMargin(budget, guests) / budget) * 100.0;
    }

    @Override
    public int getBudget() {
        return budget;
    }

    @Override
    public int getDirectExpenses() {
        return calculateTotalExpenses(guests);
    }

    @Override
    public int getMargin() {
        return calculateMargin(budget, guests);
    }

    @Override
    public String getPackageTier() {
        return getRecommendedPackage(budget);
    }

    @Override
    public String buildConfirmationPassHtml() {
        int margin = getMargin();
        String marginColor = (margin < 0) ? ThemeStyle.HEX_RED : ThemeStyle.HEX_GREEN;

        return "<html><body style='width:360px; font-family:SansSerif; background-color:#FFFFFF; color:#2A0810; padding:16px; border:2px solid #801830;'>"
                + "<div style='background-color:#801830; padding:14px; text-align:center;'>"
                + "  <div style='font-size:10px; color:#F7D794;'>✦ EVENTPLUS OFFICIAL BOOKING PASS ✦</div>"
                + "  <div style='font-family:Serif; font-size:20px; color:#FFFFFF; margin-top:4px;'><b>" + escapeHtml(title) + "</b></div>"
                + "  <div style='font-size:11px; color:#FDE8EF;'>Reservation ID: <b style='color:#F7D794;'>" + id + "</b></div>"
                + "</div>"
                + "<table width='100%' cellspacing='0' cellpadding='5' style='font-size:11px; margin-top:10px;'>"
                + "  <tr><td style='color:#6E4752;'>Host / Client:</td><td align='right'><b>" + escapeHtml(customerName) + "</b></td></tr>"
                + "  <tr><td style='color:#6E4752;'>Event Category:</td><td align='right'>" + escapeHtml(type) + "</td></tr>"
                + "  <tr><td style='color:#6E4752;'>Date &amp; Time:</td><td align='right'>" + escapeHtml(date) + " @ " + escapeHtml(time) + " (" + escapeHtml(duration) + ")</td></tr>"
                + "  <tr><td style='color:#6E4752;'>Assigned Venue:</td><td align='right' style='color:#801830;'><b>" + getVenue() + "</b></td></tr>"
                + "  <tr><td style='color:#6E4752;'>Atelier Tier:</td><td align='right'>" + getPackageTier() + "</td></tr>"
                + "  <tr><td style='color:#6E4752;'>Client Budget:</td><td align='right'><b>₱" + String.format("%,d", budget) + "</b></td></tr>"
                + "  <tr><td style='color:#6E4752;'>Projected Net Margin:</td><td align='right' style='color:" + marginColor + ";'><b>₱" + String.format("%,d", margin) + "</b></td></tr>"
                + "</table>"
                + "<div style='text-align:center; margin-top:12px; padding:8px; background-color:#FDF8F9; border:1px solid #E0C2CA; font-size:10px; color:#2A0810;'>"
                + "  Coordinator: <b>" + escapeHtml(adminName) + "</b> &bull; Status: <b style='color:#15803D;'>CONFIRMED</b>"
                + "</div>"
                + "</body></html>";
    }

    @Override
    public Object[] toTableRow() {
        String financial = String.format("₱%,d (Margin: ₱%,d)", budget, getMargin());
        return new Object[]{id, title, customerName, date, guests + " pax", getPackageTier(), financial};
    }
}
