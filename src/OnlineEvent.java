public class OnlineEvent extends Event {
    private String link;

    public OnlineEvent(String title, String date, String time, int maxParticipants,
                       Organizer organizer, String link) {
        super(title, date, time, maxParticipants, organizer);
        this.link = link;
    }

    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }

    @Override
    public String getDetails() {
        return "Online event, link: " + link;
    }

    @Override
    public String toString() {
        return "[Online] " + super.toString();
    }
}