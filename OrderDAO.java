import java.sql.*;

public class OrderDAO {

    DBConnection db = new DBConnection();

    // 1. Insert Customer
    public void addCustomer(Customer c) {

        String query = "INSERT INTO customers VALUES (?, ?, ?, ?)";

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, c.getCustomerId());
            ps.setString(2, c.getCustomerName());
            ps.setString(3, c.getEmail());
            ps.setString(4, c.getPhone());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer Added Successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2. Insert Product
    public void addProduct(Product p) {

        String query = "INSERT INTO products VALUES (?, ?, ?, ?)";

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, p.getProductId());
            ps.setString(2, p.getProductName());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getStock());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Product Added Successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3. Create Order
    public void createOrder(Order o) {

        String query = "INSERT INTO orders VALUES (?, ?, ?, ?, ?)";

        try (Connection con = db.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, o.getOrderId());
            ps.setInt(2, o.getCustomer().getCustomerId());
            ps.setInt(3, o.getProduct().getProductId());
            ps.setInt(4, o.getQuantity());
            ps.setDouble(5, o.getTotalAmount());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Order Created Successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4. Display Order Details using JOIN
    public void displayOrders() {

        String query =
            "SELECT o.orderId, c.customerName, p.productName, " +
            "o.quantity, o.totalAmount " +
            "FROM orders o " +
            "INNER JOIN customers c ON o.customerId = c.customerId " +
            "INNER JOIN products p ON o.productId = p.productId";

        try (Connection con = db.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("---------------------------");
                System.out.println("Order ID: " + rs.getInt("orderId"));
                System.out.println("Customer Name: " + rs.getString("customerName"));
                System.out.println("Product Name: " + rs.getString("productName"));
                System.out.println("Quantity: " + rs.getInt("quantity"));
                System.out.println("Total Amount: " + rs.getDouble("totalAmount"));
            }

            if (!found) {
                System.out.println("No Orders Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}