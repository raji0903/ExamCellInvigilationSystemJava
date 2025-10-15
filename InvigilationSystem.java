package invigilation;

import java.io.*;
import java.util.*;

public class InvigilationSystem {
    private ArrayList<Invigilator> invigilators = new ArrayList<>();
    private ArrayList<DutyAssignment> duties = new ArrayList<>();
    private static final String FILE_NAME = "duties.txt";

    public InvigilationSystem() {
        loadDuties();
    }

    // Add new duty assignment
    public void assignDuty(DutyAssignment duty) {
        duties.add(duty);
        saveDuties();
        System.out.println("✅ Duty assigned successfully!\n");
    }

    // View all duties
    public void viewDuties() {
        if (duties.isEmpty()) {
            System.out.println("⚠ No duties assigned yet.\n");
            return;
        }
        System.out.println("\n📋 Invigilation Duty List:");
        for (DutyAssignment d : duties) {
            System.out.println(d);
        }
    }

    // Update a duty
    public void updateDuty(int id, String newDate, String newRoom, String newSession) {
        for (DutyAssignment d : duties) {
            if (d.getId() == id) {
                duties.set(id - 1, new DutyAssignment(id, d.getInvigilatorName(), newDate, newRoom, newSession));
                saveDuties();
                System.out.println("✅ Duty updated successfully!\n");
                return;
            }
        }
        System.out.println("❌ Duty not found!\n");
    }

    // Delete a duty
    public void deleteDuty(int id) {
        duties.removeIf(d -> d.getId() == id);
        saveDuties();
        System.out.println("🗑 Duty deleted successfully!\n");
    }

    // Save data to file
    private void saveDuties() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(duties);
        } catch (IOException e) {
            System.out.println("⚠ Error saving duties: " + e.getMessage());
        }
    }

    // Load data from file
    @SuppressWarnings("unchecked")
    private void loadDuties() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            duties = (ArrayList<DutyAssignment>) ois.readObject();
        } catch (Exception e) {
            duties = new ArrayList<>();
        }
    }

    public int getNextDutyId() {
        return duties.size() + 1;
    }
}