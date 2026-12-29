import java.util.ArrayList;
import java.util.Objects;

public class Event {
    private String title;
    private String date;   // format "2026-12-20"
    private String time;   // format "18:00"
    private int maxParticipants;
    private Organizer organizer;
    private ArrayList<Participant> participants = new ArrayList<>();

    public Event(String title, String date, String time, int maxParticipants, Organizer organizer) {
        this.title = title;
        this.date = date;
        this.time = time;
        this.maxParticipants = maxParticipants;
        this.organizer = organizer;
    }

    // ---------- getters ----------
    public String getTitle() { return title; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public int getMaxParticipants() { return maxParticipants; }
    public Organizer getOrganizer() { return organizer; }
    public int getParticipantCount() { return participants.size(); }

    // ---------- setters ----------
    public void setTitle(String title) { this.title = title; }
    public void setDate(String date) { this.date = date; }
    public void setTime(String time) { this.time = time; }
    public void setOrganizer(Organizer organizer) { this.organizer = organizer; }

    // ---------- methods ----------
    // false if the event is full or this person is already registered
    public boolean addParticipant(Participant p) {
        if (isFull() || participants.contains(p)) {
            return false;
        }
        participants.add(p);
        return true;
    }

    public boolean isFull() {
        return participants.size() >= maxParticipants;
    }

    public int getFreePlaces() {
        return maxParticipants - participants.size();
    }

    public boolean sameTimeAs(Event other) {
        return date.equals(other.date) && time.equals(other.time);
    }

    public void printParticipants() {
        System.out.println("Participants of \"" + title + "\":");
        for (int i = 0; i < participants.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + participants.get(i));
        }
    }

    // Children (OnlineEvent, OfflineEvent) will override this method
    public String getDetails() {
        return "General event";
    }

    @Override
    public String toString() {
        return title + ", " + date + " " + time
                + ", organizer: " + organizer.getName()
                + ", participants: " + participants.size() + "/" + maxParticipants;
    }

    // Two events are equal if title, date and time are the same
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Event other = (Event) o;
        return title.equals(other.title) && date.equals(other.date) && time.equals(other.time);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, date, time);
    }
}
