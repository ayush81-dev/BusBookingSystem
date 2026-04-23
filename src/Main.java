import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        User user = new User();
        Booking booking = new Booking();
        Bus bus = new Bus();
        int userId = -1;

        while (true) {
            System.out.println("\n=== Bus Booking System ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. View Buses");
            System.out.println("4. Book Ticket");
            System.out.println("5. View My Bookings");
            System.out.println("6. Admin - Add Bus");
            System.out.println("7. Exit");
            System.out.print("Choose: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: user.register(); break;
                case 2: userId = user.login(); break;
                case 3: bus.viewBuses(); break;
                case 4:
                    if (userId == -1) System.out.println("Please Login First!");
                    else booking.bookTicket(userId);
                    break;
                case 5:
                    if (userId == -1) System.out.println("Please Login First!");
                    else booking.viewBookings(userId);
                    break;
                case 6: bus.addBus(); break;
                case 7:
                    System.out.println("Goodbye!");
                    System.exit(0);
            }
        }
    }
}