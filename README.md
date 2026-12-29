# Event Scheduling

A Java console application for scheduling online and offline events.

## Features
- Create organizers and participants
- Create online and offline events with a date, time and participant limit
- Store events in EventManager
- Print event details to the console
- Compare participants by email (equals and hashCode)

## Project Structure
| Class | Description |  
|---|---|
| `Main` | Entry point, demonstrates how the program works |
| `Person` | Base class for people |
| `Organizer` | Event organizer |
| `Participant` | Event participant |
| `Event` | Base class for events |
| `OnlineEvent` | Online event |
| `OfflineEvent` | Offline event |
| `EventManager` | Manages the list of events |

## OOP Principles
- **Inheritance:** `OnlineEvent` and `OfflineEvent` extend `Event`

## How to Run
1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Run `src/Main.java`.

## Author
Aiym Osmanova
