/**
 * PARENT CLASS (Superclass)
 * Holds the core identity, schedule, client, and venue capacity attributes
 * common to all event reservations.
 */
public abstract class EventBase {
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

    protected final String id;
    protected final String title;
    protected final String type;
    protected final String customerName;
    protected final String adminName;
    protected final String date;
    protected final String time;
    protected final String duration;
    protected final int guests;

    public EventBase(String id, String title, String type, String customerName,
                     String adminName, String date, String time, String duration, int guests) {
        this.id = id;
        this.title = title;
        this.type = type;
        this.customerName = customerName;
        this.adminName = adminName;
        this.date = date;
        this.time = time;
        this.duration = duration;
        this.guests = guests;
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

    public static String escapeHtml(String text) {
        if (text == null) return "";
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    // Abstract methods to be implemented by Child & Future classes
    public abstract int getBudget();
    public abstract int getDirectExpenses();
    public abstract int getMargin();
    public abstract String getPackageTier();
    public abstract String buildConfirmationPassHtml();
    public abstract Object[] toTableRow();

    // Shared Getters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getType() { return type; }
    public String getCustomerName() { return customerName; }
    public String getAdminName() { return adminName; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getDuration() { return duration; }
    public String getVenue() { return getAssignedVenue(guests); }
    public int getGuests() { return guests; }
}
