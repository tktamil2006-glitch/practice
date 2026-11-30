
import java.sql.*;

abstract class Vehicle {
    protected int vehicleId;
    protected String vehicleName;
    protected String vehicleType;
    protected double rentPerDay;
    protected String availability;

    public Vehicle(int vehicleId, String vehicleName, String vehicleType,
                   double rentPerDay, String availability) {
        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.vehicleType = vehicleType;
        this.rentPerDay = rentPerDay;
        this.availability = availability;
    }

    public abstract double calculateRent(int days);
}

class Car extends Vehicle {
    public Car(int vehicleId, String vehicleName, String vehicleType,
               double rentPerDay, String availability) {
        super(vehicleId, vehicleName, vehicleType, rentPerDay, availability);
    }

    @Override
    public double calculateRent(int days) {
        return rentPerDay * days;
    }
}

class Bike extends Vehicle {
    public Bike(int vehicleId, String vehicleName, String vehicleType,
                double rentPerDay, String availability) {
        super(vehicleId, vehicleName, vehicleType, rentPerDay, availability);
    }

    @Override
    public double calculateRent(int days) {
        return rentPerDay * days;
    }
}

class Truck extends Vehicle {
    public Truck(int vehicleId, String vehicleName, String vehicleType,
                 double rentPerDay, String availability) {
        super(vehicleId, vehicleName, vehicleType, rentPerDay, availability);
    }

    @Override
    public double calculateRent(int days) {
        return rentPerDay * days;
    }
}

class VehicleDAO {
    private Connection con;

    public VehicleDAO(Connection con) {
        this.con = con;
    }

    public void insertVehicle(Vehicle v) throws Exception {
        String query = "insert into vehicles values(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, v.vehicleId);
        ps.setString(2, v.vehicleName);
        ps.setString(3, v.vehicleType);
        ps.setDouble(4, v.rentPerDay);
        ps.setString(5, v.availability);

        ps.executeUpdate();
    }

    public void displayAvailableVehicles() throws Exception {
        ResultSet rs = con.createStatement().executeQuery(
                "select * from vehicles where availability='Available'");

        while (rs.next()) {
            System.out.println(
                    rs.getInt("vehicleId") + " " +
                    rs.getString("vehicleName") + " " +
                    rs.getString("vehicleType"));
        }
    }

    public void searchVehicle(int id) throws Exception {
        PreparedStatement ps = con.prepareStatement(
                "select * from vehicles where vehicleId=?");
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                    rs.getInt("vehicleId") + " " +
                    rs.getString("vehicleName") + " " +
                    rs.getDouble("rentPerDay"));
        }
    }

    public void updateAvailability(int id) throws Exception {
        PreparedStatement ps = con.prepareStatement(
                "update vehicles set availability='Rented' where vehicleId=?");
        ps.setInt(1, id);

        ps.executeUpdate();
    }
}

public class D7T10 {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root",
                    "root");

            Statement st = con.createStatement();

            st.executeUpdate(
                    "create table if not exists vehicles(" +
                    "vehicleId int primary key," +
                    "vehicleName varchar(100)," +
                    "vehicleType varchar(50)," +
                    "rentPerDay double," +
                    "availability varchar(20))");

            VehicleDAO dao = new VehicleDAO(con);

            Car car = new Car(101, "Swift", "Car", 2000, "Available");
            Bike bike = new Bike(102, "Pulsar", "Bike", 800, "Available");
            Truck truck = new Truck(103, "Tata Truck", "Truck", 5000, "Available");

            dao.insertVehicle(car);
            dao.insertVehicle(bike);
            dao.insertVehicle(truck);

            System.out.println("Available Vehicles:");
            dao.displayAvailableVehicles();

            System.out.println("\nSearch Vehicle:");
            dao.searchVehicle(102);

            dao.updateAvailability(102);

            System.out.println("\nRental Charges:");
            System.out.println("Car Rent for 5 Days = " + car.calculateRent(5));
            System.out.println("Bike Rent for 5 Days = " + bike.calculateRent(5));
            System.out.println("Truck Rent for 5 Days = " + truck.calculateRent(5));

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}