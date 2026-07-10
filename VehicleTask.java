package Task;

import java.sql.*;
import java.util.Scanner;

public class VehicleTask {
    static Scanner sc = new Scanner(System.in);
    static String url = "jdbc:mysql://localhost:3306/VehicleInfo";
    static String username = "root";
    static String password = "Madhus_1";

    public static void main(String[] args) {
        int option = -1;

        while (option != 0) {
            System.out.println("\n1.Add Vehicle");
            System.out.println("2.Show Vehicles");
            System.out.println("3.Search By ID");
            System.out.println("4.Search By Make");
            System.out.println("5.Update Vehicle");
            System.out.println("6.Delete Vehicle");
            System.out.println("0.Exit");
            System.out.print("Enter Choice : ");
            option = sc.nextInt();

            if (option == 1)
                addVehicle();
            else if (option == 2)
                showVehicles();
            else if (option == 3)
                searchById();
            else if (option == 4)
                searchByMake();
            else if (option == 5)
                modifyVehicle();
            else if (option == 6)
                removeVehicle();
            else if (option == 0)
                System.out.println("Thank You");
            else
                System.out.println("Invalid Choice");
        }
    }

    static void addVehicle() {
        try {
            System.out.print("Enter ID : ");
            int id = sc.nextInt();

            System.out.print("Enter Year : ");
            int year = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Model : ");
            String model = sc.nextLine();

            System.out.print("Enter Make : ");
            String make = sc.nextLine();

            Connection con = DriverManager.getConnection(url, username, password);

            PreparedStatement ps = con.prepareStatement("insert into Vehicle values(?,?,?,?)");

            ps.setInt(1, id);
            ps.setInt(2, year);
            ps.setString(3, model);
            ps.setString(4, make);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Vehicle Added");
            else
                System.out.println("Failed");

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void showVehicles() {
        try {
            Connection con = DriverManager.getConnection(url, username, password);

            PreparedStatement ps = con.prepareStatement("select * from Vehicle");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("ID : " + rs.getInt(1));
                System.out.println("Year : " + rs.getInt(2));
                System.out.println("Model : " + rs.getString(3));
                System.out.println("Make : " + rs.getString(4));
                System.out.println();
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void searchById() {
        try {
            System.out.print("Enter ID : ");
            int id = sc.nextInt();

            Connection con = DriverManager.getConnection(url, username, password);

            PreparedStatement ps = con.prepareStatement("select * from Vehicle where Id=?");

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("ID : " + rs.getInt(1));
                System.out.println("Year : " + rs.getInt(2));
                System.out.println("Model : " + rs.getString(3));
                System.out.println("Make : " + rs.getString(4));
            } else {
                System.out.println("Vehicle Not Found");
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void searchByMake() {
        try {
            sc.nextLine();

            System.out.print("Enter Make : ");
            String make = sc.nextLine();

            Connection con = DriverManager.getConnection(url, username, password);

            PreparedStatement ps = con.prepareStatement("select * from Vehicle where Make=?");

            ps.setString(1, make);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("ID : " + rs.getInt(1));
                System.out.println("Year : " + rs.getInt(2));
                System.out.println("Model : " + rs.getString(3));
                System.out.println("Make : " + rs.getString(4));
                System.out.println();
            }

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void modifyVehicle() {
        try {
            System.out.print("Enter ID : ");
            int id = sc.nextInt();

            System.out.print("Enter Year : ");
            int year = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Model : ");
            String model = sc.nextLine();

            System.out.print("Enter Make : ");
            String make = sc.nextLine();

            Connection con = DriverManager.getConnection(url, username, password);

            PreparedStatement ps = con.prepareStatement("update Vehicle set Year=?,Model=?,Make=? where Id=?");

            ps.setInt(1, year);
            ps.setString(2, model);
            ps.setString(3, make);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Updated Successfully");
            else
                System.out.println("Vehicle Not Found");

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    static void removeVehicle() {
        try {
            System.out.print("Enter ID : ");
            int id = sc.nextInt();

            Connection con = DriverManager.getConnection(url, username, password);

            PreparedStatement ps = con.prepareStatement("delete from Vehicle where Id=?");

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Deleted Successfully");
            else
                System.out.println("Vehicle Not Found");

            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}