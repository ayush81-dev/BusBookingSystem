import java.sql.*;
import java.util.Scanner;

public class User {
    Scanner sc = new Scanner(System.in);

    public void register() throws Exception {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();
        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO users (name, email, password, phone) VALUES (?,?,?,?)");
        ps.setString(1, name);
        ps.setString(2, email);
        ps.setString(3, password);
        ps.setString(4, phone);
        ps.executeUpdate();
        System.out.println("Registration Successful!");
        con.close();
    }

    public int login() throws Exception {
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM users WHERE email=? AND password=?");
        ps.setString(1, email);
        ps.setString(2, password);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Login Successful! Welcome " + rs.getString("name"));
            return rs.getInt("id");
        } else {
            System.out.println("Invalid Credentials!");
            return -1;
        }
    }
}