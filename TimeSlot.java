import java.time.LocalTime;

public class TimeSlot {
    private LocalTime startTime;
    private LocalTime endTime;

    public TimeSlot(LocalTime startTime, LocalTime endTime) {
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public boolean overlapsWith(TimeSlot other) {
        return (startTime.isBefore(other.endTime) && other.startTime.isBefore(endTime));
    }

    // Getters
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }
}

class ScheduleEntry {
    private String instructorId;
    private TimeSlot timeSlot;
    private String courseComponent;

    public ScheduleEntry(String instructorId, TimeSlot timeSlot, String courseComponent) {
        this.instructorId = instructorId;
        this.timeSlot = timeSlot;
        this.courseComponent = courseComponent;
    }

    public String getInstructorId() {
        return instructorId;
    }

    public TimeSlot getTimeSlot() {
        return timeSlot;
    }
}

import java.util.ArrayList;
import java.util.List;

class ScheduleManager {
    private List<ScheduleEntry> entries;

    public ScheduleManager() {
        entries = new ArrayList<>();
    }

    public boolean addScheduleEntry(ScheduleEntry newEntry) {
        // Check for instructor conflict
        for (ScheduleEntry entry : entries) {
            if (entry.getInstructorId().equals(newEntry.getInstructorId()) &&
                entry.getTimeSlot().overlapsWith(newEntry.getTimeSlot())) {
                System.out.println("Conflict detected for instructor " + newEntry.getInstructorId());
                return false;
            }
        }
        entries.add(newEntry);
        return true;
    }

    // For testing
    public static void main(String[] args) {
        ScheduleManager manager = new ScheduleManager();

        // Creating two overlapping time slots
        TimeSlot slot1 = new TimeSlot(LocalTime.of(9, 0), LocalTime.of(10, 30));
        TimeSlot slot2 = new TimeSlot(LocalTime.of(10, 0), LocalTime.of(11, 30));

        ScheduleEntry entry1 = new ScheduleEntry("I001", slot1, "Lecture");
        ScheduleEntry entry2 = new ScheduleEntry("I001", slot2, "Lab");

        System.out.println("Adding entry1: " + manager.addScheduleEntry(entry1)); // Expected: true
        System.out.println("Adding entry2: " + manager.addScheduleEntry(entry2)); // Expected: false (conflict)
    }
}
