import java.util.Scanner;

public class HotelReservationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalRooms = 5;
        boolean[] rooms = new boolean[totalRooms]; // false = available

        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Rooms:");
                    for (int i = 0; i < totalRooms; i++) {
                        if (!rooms[i]) {
                            System.out.println("Room " + (i + 1) + " is available");
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter room number to book (1-" + totalRooms + "): ");
                    int bookRoom = sc.nextInt();

                    if (bookRoom < 1 || bookRoom > totalRooms) {
                        System.out.println("Invalid room number!");
                    } else if (rooms[bookRoom - 1]) {
                        System.out.println("Room already booked!");
                    } else {
                        rooms[bookRoom - 1] = true;
                        System.out.println("Room " + bookRoom + " booked successfully!");
                    }
                    break;

                case 3:
                    System.out.print("Enter room number to cancel (1-" + totalRooms + "): ");
                    int cancelRoom = sc.nextInt();

                    if (cancelRoom < 1 || cancelRoom > totalRooms) {
                        System.out.println("Invalid room number!");
                    } else if (!rooms[cancelRoom - 1]) {
                        System.out.println("Room is not booked yet!");
                    } else {
                        rooms[cancelRoom - 1] = false;
                        System.out.println("Reservation cancelled for Room " + cancelRoom);
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}