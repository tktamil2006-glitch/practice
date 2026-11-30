
import java.sql.*;

class Customer {

    private int customerId;
    private String customerName;

    public Customer(int customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }
}

class Product {

    private int productId;
    private String productName;
    private double price;

    public Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }
}

class Order {

    private int orderId;
    private Customer customer;
    private Product product;
    private int quantity;
    private double totalAmount;

    public Order(int orderId, Customer customer, Product product, int quantity) {
        this.orderId = orderId;
        this.customer = customer;
        this.product = product;
        this.quantity = quantity;
        this.totalAmount = product.getPrice() * quantity;
    }

    public int getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}

class OrderDAO {

    Connection con;

    public OrderDAO() throws Exception {
        con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/day7",
                "root",
                "example-password");
    }

    public void insertCustomer(Customer c) throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "insert into customers values(?,?)");

        ps.setInt(1, c.getCustomerId());
        ps.setString(2, c.getCustomerName());

        ps.executeUpdate();

        ps.close();
    }

    public void insertProduct(Product p) throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "insert into products values(?,?,?)");

        ps.setInt(1, p.getProductId());
        ps.setString(2, p.getProductName());
        ps.setDouble(3, p.getPrice());

        ps.executeUpdate();

        ps.close();
    }

    public void createOrder(Order o) throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "insert into orders values(?,?,?,?,?)");

        ps.setInt(1, o.getOrderId());
        ps.setInt(2, o.getCustomer().getCustomerId());
        ps.setInt(3, o.getProduct().getProductId());
        ps.setInt(4, o.getQuantity());
        ps.setDouble(5, o.getTotalAmount());

        ps.executeUpdate();

        ps.close();
    }

    public void displayOrders() throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "select c.customerName,p.productName,o.quantity,o.totalAmount " +
                "from orders o " +
                "join customers c on o.customerId=c.customerId " +
                "join products p on o.productId=p.productId");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println(
                    rs.getString("customerName") + " " +
                    rs.getString("productName") + " " +
                    rs.getInt("quantity") + " " +
                    rs.getDouble("totalAmount"));
        }

        rs.close();
        ps.close();
    }
}

public class D7T7 {

    public static void main(String[] args) throws Exception {

        Customer c1 = new Customer(101, "Kishore");

        Product p1 = new Product(
                201,
                "Laptop",
                50000);

        Order o1 = new Order(
                1,
                c1,
                p1,
                2);

        OrderDAO dao = new OrderDAO();

        dao.insertCustomer(c1);

        dao.insertProduct(p1);

        dao.createOrder(o1);

        System.out.println("\nOrder Details");

        dao.displayOrders();
    }
}