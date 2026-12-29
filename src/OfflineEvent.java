public class OfflineEvent extends Event {
    private String location;

    public OfflineEvent(String title, String date, String time, int maxParticipants,
                        Organizer organizer, String location) {
        super(title, date, time, maxParticipants, organizer);
        this.location = location;
    }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    @Override
    public String getDetails() {
        return "Offline event, place: " + location;
    }

    @Override
    public String toString() {
        return "[Offline] " + super.toString();
    }
}
