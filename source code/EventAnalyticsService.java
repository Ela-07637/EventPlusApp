import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * SERVICE / ANALYTICS CLASS
 * Handles portfolio aggregation, venue utilization, and insight generation
 * across any list of EventBase objects (polymorphic).
 */
public class EventAnalyticsService {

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

    public static Map<String, CategoryStats> computeCategoryBreakdown(List<? extends EventBase> bookings) {
        Map<String, CategoryStats> map = new LinkedHashMap<>();
        for (String cat : EventBase.EVENT_CATEGORIES) {
            map.put(cat, new CategoryStats(cat));
        }
        for (EventBase b : bookings) {
            CategoryStats cs = map.computeIfAbsent(b.getType(), CategoryStats::new);
            cs.count++;
            cs.guests += b.getGuests();
            cs.revenue += b.getBudget();
            cs.expenses += b.getDirectExpenses();
            cs.margin += b.getMargin();
        }
        return map;
    }

    public static Map<String, Integer> computeVenueCounts(List<? extends EventBase> bookings) {
        Map<String, Integer> map = new LinkedHashMap<>();
        for (String v : EventBase.VENUE_NAMES) {
            map.put(v, 0);
        }
        for (EventBase b : bookings) {
            String venue = b.getVenue();
            map.put(venue, map.getOrDefault(venue, 0) + 1);
        }
        return map;
    }

    public static String buildAnalyticsInsightsHtml(List<? extends EventBase> bookings) {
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

        for (EventBase b : bookings) {
            if (b.getMargin() < 0) deficitCount++;
            totalGuests += b.getGuests();
            totalCapacity += EventBase.getVenueMaxCapacity(b.getVenue());
        }

        for (CategoryStats cs : catMap.values()) {
            if (cs.count > 0 && (topCategory == null || cs.margin > topCategory.margin)) {
                topCategory = cs;
            }
        }

        Map<String, Integer> venueCounts = computeVenueCounts(bookings);
        String topVenue = EventBase.VENUE_NAMES[0];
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
                EventBase.escapeHtml(topCategory.category), topCategory.margin, topCategory.count, topCategory.count > 1 ? "s" : "")
                : "N/A";

        String healthAlert = deficitCount > 0
                ? String.format("<span style='color:#B91C1C;'><b>⚠ %d booking(s)</b> currently have negative margins and require budget review.</span>", deficitCount)
                : "<span style='color:#15803D;'><b>✓ 100% of active bookings</b> are operating within profitable margin targets.</span>";

        return "<html><body style='font-family:SansSerif; font-size:11px; color:#2A0810; line-height:1.5;'>"
                + "&bull; <b>Top Revenue Driver:</b> " + topCatText + "<br>"
                + "&bull; <b>Most Requested Venue:</b> <b>" + EventBase.escapeHtml(topVenue) + "</b> (" + topVenueCount + " bookings) &bull; <b>Avg. Hall Fill Rate:</b> " + String.format("%.1f%%", capacityUtilization) + "<br>"
                + "&bull; <b>Portfolio Health:</b> " + healthAlert
                + "</body></html>";
    }
}
