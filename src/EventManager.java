import java.util.ArrayList;
import java.util.Comparator;

// The "data pool": stores all events and can search, filter and sort them
public class EventManager {
    private ArrayList<Event> events = new ArrayList<>();

    // adds the event; returns false if the same event already exists (uses equals)
    public boolean addEvent(Event e) {
        if (events.contains(e)) {
            return false;
        }
        events.add(e);
        return true;
    }

    public ArrayList<Event> getEvents() { return events; }

    // ---------- SEARCH ----------
    // events whose title contains the given text (ignoring upper/lower case)
    public ArrayList<Event> searchByTitle(String text) {
        ArrayList<Event> result = new ArrayList<>();
        for (Event e : events) {
            if (e.getTitle().toLowerCase().contains(text.toLowerCase())) {
                result.add(e);
            }
        }
        return result;
    }

    // ---------- FILTER ----------
    public ArrayList<Event> filterByOrganizer(Organizer o) {
        ArrayList<Event> result = new ArrayList<>();
        for (Event e : events) {
            if (e.getOrganizer().equals(o)) {
                result.add(e);
            }
        }
        return result;
    }

    public ArrayList<Event> filterByDate(String date) {
        ArrayList<Event> result = new ArrayList<>();
        for (Event e : events) {
            if (e.getDate().equals(date)) {
                result.add(e);
            }
        }
        return result;
    }

    public ArrayList<Event> filterWithFreePlaces() {
        ArrayList<Event> result = new ArrayList<>();
        for (Event e : events) {
            if (!e.isFull()) {
                result.add(e);
            }
        }
        return result;
    }

    // ---------- SORT ----------
    public void sortByDate() {
        events.sort(Comparator.comparing(Event::getDate).thenComparing(Event::getTime));
    }

    public void sortByTitle() {
        events.sort(Comparator.comparing(Event::getTitle));
    }

    // most popular events first
    public void sortByParticipantsDesc() {
        events.sort((a, b) -> b.getParticipantCount() - a.getParticipantCount());
    }

    // ---------- PRINT ----------
    public static void printList(String header, ArrayList<Event> list) {
        System.out.println(header);
        if (list.isEmpty()) {
            System.out.println("  (nothing found)");
        }
        for (Event e : list) {
            System.out.println("  - " + e);
        }
    }
}
