import java.sql.*;
import java.util.Scanner;

public class Booking {
    Scanner sc = new Scanner(System.in);

    public void bookTicket(int userId) throws Exception {
        Bus bus = new Bus();
        bus.viewBuses();

        System.out.print("\nEnter Bus ID to Book: ");
        int busId = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Number of Seats: ");
        int seats = Integer.parseInt(sc.nextLine());

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM buses WHERE id=?");
        ps.setInt(1, busId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            int available = rs.getInt("available_seats");
            double fare = rs.getDouble("fare");

            if (available >= seats) {
                double totalFare = fare * seats;

                PreparedStatement book = con.prepareStatement(
                        "INSERT INTO bookings (user_id, bus_id, booking_date, seats_booked, total_fare) VALUES (?,?,CURDATE(),?,?)");
                book.setInt(1, userId);
                book.setInt(2, busId);
                book.setInt(3, seats);
                book.setDouble(4, totalFare);
                book.executeUpdate();

                PreparedStatement update = con.prepareStatement(
                        "UPDATE buses SET available_seats=? WHERE id=?");
                update.setInt(1, available - seats);
                update.setInt(2, busId);
                update.executeUpdate();

                System.out.println("Booking Successful! Total Fare: Rs." + totalFare);
            } else {
                System.out.println("Not enough seats available!");
            }
        } else {
            System.out.println("Bus not found!");
        }
        con.close();
    }

    public void viewBookings(int userId) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "SELECT b.id, bu.bus_name, bu.from_city, bu.to_city, b.booking_date, b.seats_booked, b.total_fare " +
                        "FROM bookings b JOIN buses bu ON b.bus_id = bu.id WHERE b.user_id=?");
        ps.setInt(1, userId);
        ResultSet rs = ps.executeQuery();

        System.out.println("\n--- Your Bookings ---");
        while (rs.next()) {
            System.out.println("Booking ID: " + rs.getInt("id") +
                    " | " + rs.getString("bus_name") +
                    " | " + rs.getString("from_city") +
                    " -> " + rs.getString("to_city") +
                    " | Date: " + rs.getString("booking_date") +
                    " | Seats: " + rs.getInt("seats_booked") +
                    " | Fare: Rs." + rs.getDouble("total_fare"));
        }
        con.close();
    }
}