/**
 * FUTURE CLASS (Extensible Subclass of EventBooking / EventBase)
 * Ready-to-use template for future system expansion: multi-session / recurring
 * corporate events, seasonal galas, or multi-day conferences with series discounts.
 */
public class RecurringEventBooking extends EventBooking {
    private final int occurrences;
    private final double seriesDiscountRate; // e.g., 0.10 for 10% multi-booking discount

    public RecurringEventBooking(String id, String title, String type, String customerName,
                                 String adminName, String date, String time, String duration,
                                 int guests, int budgetPerSession, int occurrences, double seriesDiscountRate) {
        super(id, title, type, customerName, adminName, date, time, duration, guests, budgetPerSession);
        this.occurrences = Math.max(1, occurrences);
        this.seriesDiscountRate = Math.max(0.0, Math.min(0.5, seriesDiscountRate));
    }

    public int getOccurrences() {
        return occurrences;
    }

    public double getSeriesDiscountRate() {
        return seriesDiscountRate;
    }

    @Override
    public int getBudget() {
        int grossSeriesBudget = super.getBudget() * occurrences;
        return (int) Math.round(grossSeriesBudget * (1.0 - seriesDiscountRate));
    }

    @Override
    public int getDirectExpenses() {
        return super.getDirectExpenses() * occurrences;
    }

    @Override
    public int getMargin() {
        return getBudget() - getDirectExpenses();
    }

    @Override
    public String getPackageTier() {
        return super.getPackageTier() + " (" + occurrences + "x Series)";
    }

    @Override
    public String buildConfirmationPassHtml() {
        int margin = getMargin();
        String marginColor = (margin < 0) ? ThemeStyle.HEX_RED : ThemeStyle.HEX_GREEN;

        return "<html><body style='width:360px; font-family:SansSerif; background-color:#FFFFFF; color:#2A0810; padding:16px; border:2px solid #801830;'>"
                + "<div style='background-color:#801830; padding:14px; text-align:center;'>"
                + "  <div style='font-size:10px; color:#F7D794;'>✦ EVENTPLUS SERIES BOOKING PASS ✦</div>"
                + "  <div style='font-family:Serif; font-size:20px; color:#FFFFFF; margin-top:4px;'><b>" + escapeHtml(title) + "</b></div>"
                + "  <div style='font-size:11px; color:#FDE8EF;'>Series ID: <b style='color:#F7D794;'>" + id + "</b> (" + occurrences + " Sessions)</div>"
                + "</div>"
                + "<table width='100%' cellspacing='0' cellpadding='5' style='font-size:11px; margin-top:10px;'>"
                + "  <tr><td style='color:#6E4752;'>Host / Client:</td><td align='right'><b>" + escapeHtml(customerName) + "</b></td></tr>"
                + "  <tr><td style='color:#6E4752;'>Start Date &amp; Time:</td><td align='right'>" + escapeHtml(date) + " @ " + escapeHtml(time) + "</td></tr>"
                + "  <tr><td style='color:#6E4752;'>Assigned Venue:</td><td align='right' style='color:#801830;'><b>" + getVenue() + "</b></td></tr>"
                + "  <tr><td style='color:#6E4752;'>Series Package:</td><td align='right'>" + getPackageTier() + "</td></tr>"
                + "  <tr><td style='color:#6E4752;'>Series Discount:</td><td align='right'>" + String.format("%.0f%%", seriesDiscountRate * 100) + "</td></tr>"
                + "  <tr><td style='color:#6E4752;'>Total Series Budget:</td><td align='right'><b>₱" + String.format("%,d", getBudget()) + "</b></td></tr>"
                + "  <tr><td style='color:#6E4752;'>Projected Net Margin:</td><td align='right' style='color:" + marginColor + ";'><b>₱" + String.format("%,d", margin) + "</b></td></tr>"
                + "</table>"
                + "</body></html>";
    }
}
