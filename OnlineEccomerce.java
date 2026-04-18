import java.util.*;

// Product Class
class Product {
    int productId;
    String productName;
    double productPrice;

    Product(int id, String name, double price) {
        this.productId = id;
        this.productName = name;
        this.productPrice = price;
    }
}

// Order Class
class Order {
    String customerName;
    Product[] products;

    Order(String name, Product[] prod) {
        this.products = prod;
        this.customerName = name;
    }

   
    public double calculateBill() {
        double total = 0;
        for (Product p : products) {
            total += p.productPrice;
        }
        return total;
    }

    // with discount (method overloading)
    public double calculateBill(double discountPercent) {
        double total = calculateBill();
        double discountAmount = total * discountPercent / 100;
        return total - discountAmount;
    }

    // Generate Bill
    public String generateBill(double finalAmount) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n-------- BILL --------\n");
        sb.append("Customer: ").append(customerName).append("\n");

        for (Product p : products) {
            sb.append(p.productId).append(" ")
              .append(p.productName).append(" ")
              .append(p.productPrice).append("\n");
        }

        sb.append("Total Amount: ").append(finalAmount).append("\n");
        return sb.toString();
    }
}

// Payment Interface
interface Payment {
    void pay(double amount);
    void refund(double amount);
}

// UPI Payment
class UPIPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid using UPI: " + amount);
    }

    public void refund(double amount) {
        System.out.println("Refunded via UPI: " + amount);
    }
}

// Card Payment
class CardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid using Card: " + amount);
    }

    public void refund(double amount) {
        System.out.println("Refunded via Card: " + amount);
    }
}

// Main Class
class OnlineEcommerce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter the number of products:");
            int n = sc.nextInt();

            if (n <= 0) {
                throw new IllegalArgumentException("Product count must be greater than 0");
            }

            Product[] products = new Product[n];

            for (int i = 0; i < n; i++) {
                System.out.println("\nEnter details of product " + (i + 1));

                System.out.print("Product ID: ");
                int productId = sc.nextInt();

                System.out.print("Product Name: ");
                String productName = sc.next();

                System.out.print("Product Price: ");
                double price = sc.nextDouble();

                products[i] = new Product(productId, productName, price);
            }

            System.out.print("\nEnter Customer Name: ");
            String customerName = sc.next();

            Order order = new Order(customerName, products);

            System.out.print("Enter discount percentage (0 if none): ");
            double discount = sc.nextDouble();

            double finalAmount;
            if (discount > 0) {
                finalAmount = order.calculateBill(discount);
            } else {
                finalAmount = order.calculateBill();
            }

            // Print Bill
            System.out.println(order.generateBill(finalAmount));

            // Payment
            System.out.println("\nChoose Payment Method:");
            System.out.println("1. UPI");
            System.out.println("2. Card");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();
            Payment payment;

            switch (ch) {
                case 1:
                    payment = new UPIPayment();
                    break;
                case 2:
                    payment = new CardPayment();
                    break;
                default:
                    throw new IllegalArgumentException("Invalid payment option");
            }

            payment.pay(finalAmount);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input type entered");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Something went wrong");
        }

        sc.close();
    }
}