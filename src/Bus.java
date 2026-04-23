import java.sql.*;
import java.util.Scanner;

public class Bus {
    Scanner sc = new Scanner(System.in);

    public void viewBuses() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM buses");

        System.out.println("\n--- Available Buses ---");
        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id") +
                    " | " + rs.getString("bus_name") +
                    " | " + rs.getString("from_city") +
                    " -> " + rs.getString("to_city") +
                    " | Departure: " + rs.getString("departure_time") +
                    " | Seats: " + rs.getInt("available_seats") +
                    " | Fare: " + rs.getDouble("fare"));
        }
        con.close();
    }

    public void addBus() throws Exception {
        System.out.print("Bus Name: ");
        String name = sc.nextLine();
        System.out.print("From City: ");
        String from = sc.nextLine();
        System.out.print("To City: ");
        String to = sc.nextLine();
        System.out.print("Departure Time: ");
        String time = sc.nextLine();
        System.out.print("Total Seats: ");
        int seats = Integer.parseInt(sc.nextLine());
        System.out.print("Fare: ");
        double fare = Double.parseDouble(sc.nextLine());

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO buses (bus_name, from_city, to_city, departure_time, total_seats, available_seats, fare) VALUES (?,?,?,?,?,?,?)");
        ps.setString(1, name);
        ps.setString(2, from);
        ps.setString(3, to);
        ps.setString(4, time);
        ps.setInt(5, seats);
        ps.setInt(6, seats);
        ps.setDouble(7, fare);
        ps.executeUpdate();
        System.out.println("Bus Added Successfully!");
        con.close();
    }
}