package com.meetingroom;
import java.util.*;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MeetingManagementSystem system = new MeetingManagementSystem(); 

        while (true) {
            System.out.println("\n1. Add bookings");
            System.out.println("2. View All bookings");
            System.out.println("3. Search bookings");
            System.out.println("4. Update bookings");
            System.out.println("5. Delete bookings");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int user = sc.nextInt();
            sc.nextLine();

            switch (user) {
                case 1:
                    System.out.println("1. Small Room");
                    System.out.println("2. Medium Room");
                    System.out.println("3. Large Room");
                    int input = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter ID: ");
                    String id = sc.next();
                    System.out.print("Enter Organizer Name: ");
                    String or = sc.next();
                    System.out.print("Enter hours: ");
                    int hrs = sc.nextInt();
                    System.out.print("Enter base rate: ");
                    double r = sc.nextDouble();

                    if (input == 1) {
                        System.out.print("Enter maxCapacity: ");
                        int maxc = sc.nextInt();
                        system.add(new SmallRoom(id, or, hrs, r, maxc));
                    } else if (input == 2) {
                        System.out.print("Has projector (true/false): ");
                        boolean projector = sc.nextBoolean();
                        MediumRoom m=new MediumRoom(id, or, hrs, r, projector);
                        system.add(m);
                    } else if (input == 3) {
                        System.out.print("Has video conference (true/false): ");
                        boolean video = sc.nextBoolean();
                        System.out.print("Catering included (true/false): ");
                        boolean catering = sc.nextBoolean();
                        system.add(new LargeRoom(id, or, hrs, r, video, catering));
                    }
                    break;

                case 2:
                    system.display();
                    break;

                case 3:
                    System.out.print("Enter Room ID to search: ");
                    String searchId = sc.next();
                    system.search(searchId);
                    break;

                case 4:
                    System.out.print("Enter Room ID to update: ");
                    String updateId = sc.next();
                    system.update(updateId, sc);
                    break;

                case 5:
                    System.out.print("Enter Room ID to delete: ");
                    String deleteId = sc.next();
                    system.delete(deleteId);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}