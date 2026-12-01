import java.util.*;

public class EventBooking {
    public static final String[] EVENT_CATEGORIES = {
            "Wedding",
            "Birthday / Debut",
            "Corporate Summit",
            "Concert / Show",
            "Gala Dinner"
    };

    public static final String[] VENUE_NAMES = {
            "The Burgundy Pavilion",
            "Grand Ballroom",
            "Convention Hall"
    };

    private final String id;
    private final String title;
    private final String type;
    private final String customerName;
    private final String adminName;
    private final String date;
    private final String time;
    private final String duration;
    private final int guests;
    private final int budget;

    public EventBooking(String id, String title, String type, String customerName,
                        String adminName, String date, String time, String duration,
                        int guests, int budget) {
        this.id = id;
        this.title = title;
        this.type = type;
        this.customerName = customerName;
        this.adminName = adminName;
        this.date = date;
        this.time = time;
        this.duration = duration;
        this.guests = guests;
        this.budget = budget;
    }

    public static String getAssignedVenue(int guests) {
        if (guests <= 250) return "The Burgundy Pavilion";
        if (guests <= 500) return "Grand Ballroom";
        return "Convention Hall";
    }

    public static int getVenueMaxCapacity(String venueName) {
        if ("The Burgundy Pavilion".equals(venueName)) return 250;
        if ("Grand Ballroom".equals(venueName)) return 500;
        return 1000;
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

    public static String escapeHtml(String text) {
        if (text == null) return "";
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    // ==================== DATA ANALYTICS AGGREGATION HELPERS ====================
    public static class CategoryStats {
        public final String category;
        public int count = 0;
        public int guests = 0;
        public int revenue = 0;
        public int expenses = 0;
        public int margin = 0;

        public CategoryStats(String category) {
            this.category = category;
        }

        public double getMarginPercent() {
            if (revenue <= 0) return 0.0;
            return ((double) margin / revenue) * 100.0;
        }
    }

    public static Map<String, CategoryStats> computeCategoryBreakdown(List<EventBooking> bookings) {
        Map<String, CategoryStats> map = new LinkedHashMap<>();
        for (String cat : EVENT_CATEGORIES) {
            map.put(cat, new CategoryStats(cat));
        }
        for (EventBooking b : bookings) {
            CategoryStats cs = map.computeIfAbsent(b.getType(), CategoryStats::new);
            cs.count++;
            cs.guests += b.getGuests();
            cs.revenue += b.getBudget();
            cs.expenses += b.getDirectExpenses();
            cs.margin += b.getMargin();
        }
        return map;
    }

    public static Map<String, Integer> computeVenueCounts(List<EventBooking> bookings) {
        Map<String, Integer> map = new LinkedHashMap<>();
        for (String v : VENUE_NAMES) {
            map.put(v, 0);
        }
        for (EventBooking b : bookings) {
            String venue = b.getVenue();
            map.put(venue, map.getOrDefault(venue, 0) + 1);
        }
        return map;
    }

    public static String buildAnalyticsInsightsHtml(List<EventBooking> bookings) {
        if (bookings.isEmpty()) {
            return "<html><body style='font-family:SansSerif; color:#6E4752; font-size:11px; padding:4px;'>"
                    + "<b>No reservation data recorded yet.</b> Book an event or click <b>✦ Load Sample Dataset</b> above to generate live category profitability, venue demand, and margin insights."
                    + "</body></html>";
        }

        Map<String, CategoryStats> catMap = computeCategoryBreakdown(bookings);
        CategoryStats topCategory = null;
        int deficitCount = 0;
        int totalGuests = 0;
        int totalCapacity = 0;

        for (EventBooking b : bookings) {
            if (b.getMargin() < 0) deficitCount++;
            totalGuests += b.getGuests();
            totalCapacity += getVenueMaxCapacity(b.getVenue());
        }

        for (CategoryStats cs : catMap.values()) {
            if (cs.count > 0 && (topCategory == null || cs.margin > topCategory.margin)) {
                topCategory = cs;
            }
        }

        Map<String, Integer> venueCounts = computeVenueCounts(bookings);
        String topVenue = VENUE_NAMES[0];
        int topVenueCount = -1;
        for (Map.Entry<String, Integer> entry : venueCounts.entrySet()) {
            if (entry.getValue() > topVenueCount) {
                topVenueCount = entry.getValue();
                topVenue = entry.getKey();
            }
        }

        double capacityUtilization = totalCapacity > 0 ? ((double) totalGuests / totalCapacity) * 100.0 : 0.0;
        String topCatText = (topCategory != null)
                ? String.format("<b>%s</b> (Net Margin: <span style='color:#15803D;'>₱%,d</span> across %d event%s)",
                escapeHtml(topCategory.category), topCategory.margin, topCategory.count, topCategory.count > 1 ? "s" : "")
                : "N/A";

        String healthAlert = deficitCount > 0
                ? String.format("<span style='color:#B91C1C;'><b>⚠ %d booking(s)</b> currently have negative margins and require budget review.</span>", deficitCount)
                : "<span style='color:#15803D;'><b>✓ 100% of active bookings</b> are operating within profitable margin targets.</span>";

        return "<html><body style='font-family:SansSerif; font-size:11px; color:#2A0810; line-height:1.5;'>"
                + "&bull; <b>Top Revenue Driver:</b> " + topCatText + "<br>"
                + "&bull; <b>Most Requested Venue:</b> <b>" + escapeHtml(topVenue) + "</b> (" + topVenueCount + " bookings) &bull; <b>Avg. Hall Fill Rate:</b> " + String.format("%.1f%%", capacityUtilization) + "<br>"
                + "&bull; <b>Portfolio Health:</b> " + healthAlert
                + "</body></html>";
    }

    // ==================== HTML FOLIO & INVITATION BUILDERS ====================
    public static String buildLiveSummaryHtml(String title, String type, String customer,
                                              String admin, String date, String time,
                                              String duration, int guests, int budget) {
        String safeTitle = title.isEmpty() ? "Untitled Celebration" : escapeHtml(title);
        String safeCust = customer.isEmpty() ? "Not specified" : escapeHtml(customer);
        String safeAdmin = admin.isEmpty() ? "Unassigned" : escapeHtml(admin);
        String venue = getAssignedVenue(guests);
        String pkg = getRecommendedPackage(budget);

        int venueCost = getVenueCost(guests);
        int cateringCost = 500 * guests;
        int stylingAndTech = 30000;
        int totalExpenses = venueCost + cateringCost + stylingAndTech;
        int margin = budget - totalExpenses;
        double marginPct = calculateMarginPercent(budget, guests);

        String marginColor = (margin < 0) ? ThemeStyle.HEX_RED : ThemeStyle.HEX_GREEN;
        String marginBadge = (margin < 0)
                ? String.format("-₱%,d (%.1f%%) DEFICIT", Math.abs(margin), marginPct)
                : String.format("+₱%,d (%.1f%%)", margin, marginPct);

        return "<html><body style='width:305px; font-family:SansSerif; background-color:#FFFFFF; color:#2A0810; margin:0; padding:0;'>"
                + "<div style='background-color:#801830; padding:14px;'>"
                + "  <div style='font-size:9px; color:#F7D794;'><b>✦ LIVE RESERVATION FOLIO</b></div>"
                + "  <div style='font-family:Serif; font-size:17px; color:#FFFFFF; margin-top:3px;'><b>" + safeTitle + "</b></div>"
                + "  <div style='font-size:11px; color:#FDE8EF; margin-top:2px;'>" + escapeHtml(type) + " &bull; " + pkg + "</div>"
                + "</div>"

                + "<div style='padding:12px 14px;'>"
                + "  <table width='100%' cellspacing='0' cellpadding='3' style='font-size:11px;'>"
                + "    <tr><td style='color:#6E4752;'>Host / Client</td><td align='right' style='color:#2A0810;'><b>" + safeCust + "</b></td></tr>"
                + "    <tr><td style='color:#6E4752;'>Coordinator</td><td align='right' style='color:#2A0810;'>" + safeAdmin + "</td></tr>"
                + "    <tr><td style='color:#6E4752;'>Schedule</td><td align='right' style='color:#2A0810;'>" + escapeHtml(date) + " @ " + escapeHtml(time) + "</td></tr>"
                + "    <tr><td style='color:#6E4752;'>Duration</td><td align='right' style='color:#2A0810;'>" + escapeHtml(duration) + "</td></tr>"
                + "    <tr><td style='color:#6E4752;'>Assigned Hall</td><td align='right' style='color:#801830;'><b>" + venue + "</b></td></tr>"
                + "    <tr><td style='color:#6E4752;'>Guest Scale</td><td align='right' style='color:#2A0810;'><b>" + String.format("%,d pax", guests) + "</b></td></tr>"
                + "  </table>"

                + "  <hr style='border:0; border-top:1px solid #E0C2CA; margin:10px 0;'>"

                + "  <div style='font-size:9px; color:#801830; margin-bottom:4px;'><b>ITEMIZED COST ESTIMATE</b></div>"
                + "  <table width='100%' cellspacing='0' cellpadding='3' style='font-size:10px;'>"
                + "    <tr><td style='color:#6E4752;'>Catering (₱500/pax)</td><td align='right' style='color:#2A0810;'>₱" + String.format("%,d", cateringCost) + "</td></tr>"
                + "    <tr><td style='color:#6E4752;'>Venue Rental</td><td align='right' style='color:#2A0810;'>₱" + String.format("%,d", venueCost) + "</td></tr>"
                + "    <tr><td style='color:#6E4752;'>Styling &amp; Production</td><td align='right' style='color:#2A0810;'>₱" + String.format("%,d", stylingAndTech) + "</td></tr>"
                + "    <tr><td style='color:#2A0810; padding-top:5px;'><b>Total Direct Costs</b></td><td align='right' style='color:#2A0810; padding-top:5px;'><b>₱" + String.format("%,d", totalExpenses) + "</b></td></tr>"
                + "    <tr><td style='color:#801830;'><b>Client Budget</b></td><td align='right' style='color:#801830;'><b>₱" + String.format("%,d", budget) + "</b></td></tr>"
                + "  </table>"

                + "  <div style='background-color:#FDF8F9; border:1px solid " + marginColor + "; padding:10px; margin-top:12px; text-align:center;'>"
                + "    <div style='font-size:9px; color:#6E4752;'>PROJECTED NET MARGIN</div>"
                + "    <div style='font-size:14px; color:" + marginColor + "; margin-top:3px;'><b>" + marginBadge + "</b></div>"
                + "  </div>"
                + "</div>"
                + "</body></html>";
    }

    public static String buildInvitationPreviewHtml(String title, String type, String customer,
                                                    String date, String time, int guests,
                                                    int budget, boolean burgundyTheme) {
        String safeTitle = title.isEmpty() ? "The Autumn Rose Gala" : escapeHtml(title);
        String safeHost = customer.isEmpty() ? "Honored Host" : escapeHtml(customer);
        String venue = getAssignedVenue(guests);
        String pkg = getRecommendedPackage(budget);

        String bg = burgundyTheme ? "#801830" : "#FFFFFF";
        String outerBorder = burgundyTheme ? "#F7D794" : "#801830";
        String eyebrowCol = burgundyTheme ? "#F7D794" : "#801830";
        String titleCol = burgundyTheme ? "#FFFFFF" : "#2A0810";
        String bodyCol = burgundyTheme ? "#FDE8EF" : "#6E4752";
        String accentCol = burgundyTheme ? "#F7D794" : "#801830";

        return "<html><body style='width:295px; font-family:SansSerif; padding:14px;'>"
                + "<div style='background-color:" + bg + "; border:2px solid " + outerBorder + "; padding:22px 18px; text-align:center;'>"
                + "  <div style='font-size:9px; color:" + eyebrowCol + ";'><b>✦ OFFICIAL E-INVITATION PREVIEW ✦</b></div>"
                + "  <div style='font-size:10px; color:" + bodyCol + "; margin-top:12px;'>TOGETHER WITH THEIR FAMILIES</div>"
                + "  <div style='font-size:12px; color:" + accentCol + "; margin-top:3px;'><b>" + safeHost + "</b></div>"
                + "  <div style='font-size:10px; color:" + bodyCol + "; margin-top:4px;'>CORDIALLY INVITE YOU TO</div>"
                + "  <div style='font-family:Serif; font-size:20px; color:" + titleCol + "; margin-top:10px; margin-bottom:6px;'><b>" + safeTitle + "</b></div>"
                + "  <div style='font-size:10px; color:" + eyebrowCol + ";'><i>" + escapeHtml(type) + " &bull; " + pkg + "</i></div>"
                + "  <hr style='border:0; border-top:1px solid " + outerBorder + "; margin:14px 24px;'>"
                + "  <div style='font-size:11px; color:" + titleCol + ";'><b>" + escapeHtml(date) + " at " + escapeHtml(time) + "</b></div>"
                + "  <div style='font-size:11px; color:" + accentCol + "; margin-top:4px;'><b>" + venue + "</b></div>"
                + "  <div style='font-size:9px; color:" + bodyCol + "; margin-top:12px;'>CURATED BY EVENTPLUS ATELIER</div>"
                + "</div>"
                + "</body></html>";
    }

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
                + "  <tr><td style='color:#6E4752;'>Assigned Venue:</td><td align='right' style='color:#801830;'><b>" + getAssignedVenue(guests) + "</b></td></tr>"
                + "  <tr><td style='color:#6E4752;'>Atelier Tier:</td><td align='right'>" + getRecommendedPackage(budget) + "</td></tr>"
                + "  <tr><td style='color:#6E4752;'>Client Budget:</td><td align='right'><b>₱" + String.format("%,d", budget) + "</b></td></tr>"
                + "  <tr><td style='color:#6E4752;'>Projected Net Margin:</td><td align='right' style='color:" + marginColor + ";'><b>₱" + String.format("%,d", margin) + "</b></td></tr>"
                + "</table>"
                + "<div style='text-align:center; margin-top:12px; padding:8px; background-color:#FDF8F9; border:1px solid #E0C2CA; font-size:10px; color:#2A0810;'>"
                + "  Coordinator: <b>" + escapeHtml(adminName) + "</b> &bull; Status: <b style='color:#15803D;'>CONFIRMED</b>"
                + "</div>"
                + "</body></html>";
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getType() { return type; }
    public String getVenue() { return getAssignedVenue(guests); }
    public int getGuests() { return guests; }
    public int getBudget() { return budget; }
    public int getDirectExpenses() { return calculateTotalExpenses(guests); }
    public int getMargin() { return calculateMargin(budget, guests); }

    public Object[] toTableRow() {
        String pkg = getRecommendedPackage(budget);
        String financial = String.format("₱%,d (Margin: ₱%,d)", budget, getMargin());
        return new Object[]{id, title, customerName, date, guests + " pax", pkg, financial};
    }
}