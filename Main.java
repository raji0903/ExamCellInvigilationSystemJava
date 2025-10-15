package invigilation;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InvigilationSystem system = new InvigilationSystem();

        while (true) {
            System.out.println("\n=== Exam Cell Invigilation System ===");
            System.out.println("1. Assign Duty");
            System.out.println("2. View Duties");
            System.out.println("3. Update Duty");
            System.out.println("4. Delete Duty");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Invigilator Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Exam Date (YYYY-MM-DD): ");
                    String date = sc.nextLine();
                    System.out.print("Enter Room Number: ");
                    String room = sc.nextLine();
                    System.out.print("Enter Session (FN/AN): ");
                    String session = sc.nextLine();

                    DutyAssignment duty = new DutyAssignment(system.getNextDutyId(), name, date, room, session);
                    system.assignDuty(duty);
                }
                case 2 -> system.viewDuties();
                case 3 -> {
                    System.out.print("Enter Duty ID to update: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Date: ");
                    String date = sc.nextLine();
                    System.out.print("New Room: ");
                    String room = sc.nextLine();
                    System.out.print("New Session: ");
                    String session = sc.nextLine();
                    system.updateDuty(id, date, room, session);
                }
                case 4 -> {
                    System.out.print("Enter Duty ID to delete: ");
                    int id = sc.nextInt();
                    system.deleteDuty(id);
                }
                case 5 -> {
                    System.out.println("👋 Exiting... Thank you!");
                    System.exit(0);
                }
                default -> System.out.println("❌ Invalid choice!");
            }
        }
    }
}