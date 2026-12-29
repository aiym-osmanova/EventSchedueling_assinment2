import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // 1. Organizers and participants
        Organizer org1 = new Organizer("Aigerim", "aigerim@mail.com");
        Organizer org2 = new Organizer("Dana", "dana@mail.com");

        Participant p1 = new Participant("Aruzhan", "aruzhan@mail.com", 19);
        Participant p2 = new Participant("Nurlan", "nurlan@mail.com", 20);
        Participant p3 = new Participant("Madina", "madina@mail.com", 18);
        Participant p4 = new Participant("Aiym", "aiym@mail.com", 17);

        // 2. Events of different types (inheritance)
        Event e1 = new OfflineEvent("Java Workshop", "2026-12-20", "18:00", 2, org1, "Room 301");
        Event e2 = new OnlineEvent("Movie Night", "2026-12-20", "20:00", 5, org2, "zoom.us/movie");
        Event e3 = new OfflineEvent("Hackathon", "2026-12-25", "10:00", 3, org1, "Main hall");
        Event e4 = new OnlineEvent("Python Meetup", "2026-12-18", "17:00", 4, org2, "meet.com/python");

        // 3. Data pool
        EventManager manager = new EventManager();
        manager.addEvent(e1);
        manager.addEvent(e2);
        manager.addEvent(e3);
        manager.addEvent(e4);

        // trying to add the same event again (equals says it is a duplicate)
        Event duplicate = new OfflineEvent("Java Workshop", "2026-12-20", "18:00", 10, org2, "Other room");
        System.out.println("Duplicate added? " + manager.addEvent(duplicate));
        System.out.println();

        // 4. Registering participants
        e1.addParticipant(p1);
        e1.addParticipant(p2);
        System.out.println("Madina added to Java Workshop? " + e1.addParticipant(p3)); // full
        e2.addParticipant(p3);
        e2.addParticipant(p4);
        System.out.println("Madina added to Movie Night twice? " + e2.addParticipant(p3)); // already there
        e1.printParticipants();
        e2.printParticipants();
        System.out.println();

        // 5. Polymorphism: same method call, different result
        EventManager.printList("All events:", manager.getEvents());
        System.out.println();
        System.out.println("Details of each event:");
        for (Event e : manager.getEvents()) {
            System.out.println("  " + e.getTitle() + " -> " + e.getDetails());
        }
        System.out.println();

        ArrayList<Person> people = new ArrayList<>();
        people.add(org1);
        people.add(p1);
        people.add(p4);
        System.out.println("People:");
        for (Person person : people) {
            System.out.println("  " + person);   // getRole() differs for each type
        }
        System.out.println();

        // 6. Search
        EventManager.printList("Search 'java':", manager.searchByTitle("java"));
        EventManager.printList("Search 'xyz':", manager.searchByTitle("xyz"));
        System.out.println();

        // 7. Filter
        EventManager.printList("Events of Aigerim:", manager.filterByOrganizer(org1));
        EventManager.printList("Events on 2026-12-20:", manager.filterByDate("2026-12-20"));
        EventManager.printList("Events with free places:", manager.filterWithFreePlaces());
        System.out.println();

        // 8. Sort
        manager.sortByDate();
        EventManager.printList("Sorted by date:", manager.getEvents());
        manager.sortByTitle();
        EventManager.printList("Sorted by title:", manager.getEvents());
        manager.sortByParticipantsDesc();
        EventManager.printList("Sorted by number of participants (most first):", manager.getEvents());
        System.out.println();

        // 9. equals and hashCode
        Participant copyOfAiym = new Participant("Aiym K.", "aiym@mail.com", 17);
        System.out.println("p4 equals copyOfAiym (same email)? " + p4.equals(copyOfAiym));
        System.out.println("Same hashCode? " + (p4.hashCode() == copyOfAiym.hashCode()));
        System.out.println("p4 == copyOfAiym (same object)? " + (p4 == copyOfAiym));
    }
}