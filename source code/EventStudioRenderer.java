/**
 * HELPER / PRESENTATION CLASS
 * Separated HTML folio & e-invitation card builders from the core data model.
 */
public class EventStudioRenderer {

    public static String buildLiveSummaryHtml(String title, String type, String customer,
                                              String admin, String date, String time,
                                              String duration, int guests, int budget) {
        String safeTitle = title.isEmpty() ? "Untitled Celebration" : EventBase.escapeHtml(title);
        String safeCust = customer.isEmpty() ? "Not specified" : EventBase.escapeHtml(customer);
        String safeAdmin = admin.isEmpty() ? "Unassigned" : EventBase.escapeHtml(admin);
        String venue = EventBase.getAssignedVenue(guests);
        String pkg = EventBooking.getRecommendedPackage(budget);

        int venueCost = EventBooking.getVenueCost(guests);
        int cateringCost = 500 * guests;
        int stylingAndTech = 30000;
        int totalExpenses = venueCost + cateringCost + stylingAndTech;
        int margin = budget - totalExpenses;
        double marginPct = EventBooking.calculateMarginPercent(budget, guests);

        String marginColor = (margin < 0) ? ThemeStyle.HEX_RED : ThemeStyle.HEX_GREEN;
        String marginBadge = (margin < 0)
                ? String.format("-₱%,d (%.1f%%) DEFICIT", Math.abs(margin), marginPct)
                : String.format("+₱%,d (%.1f%%)", margin, marginPct);

        return "<html><body style='width:305px; font-family:SansSerif; background-color:#FFFFFF; color:#2A0810; margin:0; padding:0;'>"
                + "<div style='background-color:#801830; padding:14px;'>"
                + "  <div style='font-size:9px; color:#F7D794;'><b>✦ LIVE RESERVATION FOLIO</b></div>"
                + "  <div style='font-family:Serif; font-size:17px; color:#FFFFFF; margin-top:3px;'><b>" + safeTitle + "</b></div>"
                + "  <div style='font-size:11px; color:#FDE8EF; margin-top:2px;'>" + EventBase.escapeHtml(type) + " &bull; " + pkg + "</div>"
                + "</div>"
                + "<div style='padding:12px 14px;'>"
                + "  <table width='100%' cellspacing='0' cellpadding='3' style='font-size:11px;'>"
                + "    <tr><td style='color:#6E4752;'>Host / Client</td><td align='right' style='color:#2A0810;'><b>" + safeCust + "</b></td></tr>"
                + "    <tr><td style='color:#6E4752;'>Coordinator</td><td align='right' style='color:#2A0810;'>" + safeAdmin + "</td></tr>"
                + "    <tr><td style='color:#6E4752;'>Schedule</td><td align='right' style='color:#2A0810;'>" + EventBase.escapeHtml(date) + " @ " + EventBase.escapeHtml(time) + "</td></tr>"
                + "    <tr><td style='color:#6E4752;'>Duration</td><td align='right' style='color:#2A0810;'>" + EventBase.escapeHtml(duration) + "</td></tr>"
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
        String safeTitle = title.isEmpty() ? "The Autumn Rose Gala" : EventBase.escapeHtml(title);
        String safeHost = customer.isEmpty() ? "Honored Host" : EventBase.escapeHtml(customer);
        String venue = EventBase.getAssignedVenue(guests);
        String pkg = EventBooking.getRecommendedPackage(budget);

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
                + "  <div style='font-size:10px; color:" + eyebrowCol + ";'><i>" + EventBase.escapeHtml(type) + " &bull; " + pkg + "</i></div>"
                + "  <hr style='border:0; border-top:1px solid " + outerBorder + "; margin:14px 24px;'>"
                + "  <div style='font-size:11px; color:" + titleCol + ";'><b>" + EventBase.escapeHtml(date) + " at " + EventBase.escapeHtml(time) + "</b></div>"
                + "  <div style='font-size:11px; color:" + accentCol + "; margin-top:4px;'><b>" + venue + "</b></div>"
                + "  <div style='font-size:9px; color:" + bodyCol + "; margin-top:12px;'>CURATED BY EVENTPLUS ATELIER</div>"
                + "</div>"
                + "</body></html>";
    }
}
