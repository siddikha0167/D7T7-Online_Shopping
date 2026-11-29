import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        OrderDAO dao = new OrderDAO();

        int choice;

        do {

            System.out.println("\n===== ONLINE SHOPPING ORDER MANAGEMENT =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Add Product");
            System.out.println("3. Create Order");
            System.out.println("4. Display All Orders");
            System.out.println("5. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Customer ID: ");
                    int cid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String cname = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    Customer c = new Customer(
                        cid, cname, email, phone
                    );

                    dao.addCustomer(c);
                    break;

                case 2:

                    System.out.print("Enter Product ID: ");
                    int pid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String pname = sc.nextLine();

                    System.out.print("Enter Product Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Stock: ");
                    int stock = sc.nextInt();

                    Product p = new Product(
                        pid, pname, price, stock
                    );

                    dao.addProduct(p);
                    break;

                case 3:

                    System.out.print("Enter Order ID: ");
                    int oid = sc.nextInt();

                    System.out.print("Enter Customer ID: ");
                    int customerId = sc.nextInt();

                    System.out.print("Enter Product ID: ");
                    int productId = sc.nextInt();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String customerName = sc.nextLine();

                    System.out.print("Enter Customer Email: ");
                    String customerEmail = sc.nextLine();

                    System.out.print("Enter Customer Phone: ");
                    String customerPhone = sc.nextLine();

                    Customer customer = new Customer(
                        customerId, customerName,
                        customerEmail, customerPhone
                    );

                    System.out.print("Enter Product Name: ");
                    String productName = sc.nextLine();

                    System.out.print("Enter Product Price: ");
                    double productPrice = sc.nextDouble();

                    System.out.print("Enter Product Stock: ");
                    int productStock = sc.nextInt();

                    Product product = new Product(
                        productId, productName,
                        productPrice, productStock
                    );

                    Order order = new Order(
                        oid, customer, product, quantity
                    );

                    order.displayOrder();

                    dao.createOrder(order);
                    break;

                case 4:

                    dao.displayOrders();
                    break;

                case 5:

                    System.out.println("Thank You!");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}