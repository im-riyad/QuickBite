import java.util.Scanner;

abstract class MenuItem {
    protected int code;
    protected String title;
    protected double cost;

    public MenuItem(int code, String title, double cost) {
        this.code = code;
        this.title = title;
        this.cost = cost;
    }

    public abstract String extraInfo();

    public void display() {
        System.out.printf("%d | %-20s - Tk %.2f [%s]\n", code, title, cost, extraInfo());
    }

    public double getCost() { return cost; }
    public String getTitle() { return title; }
}

class BurgerItem extends MenuItem {
    private String spiceLevel;

    public BurgerItem(int code, String title, double cost, String spiceLevel) {
        super(code, title, cost);
        this.spiceLevel = spiceLevel;
    }

    @Override
    public String extraInfo() { return "Spice: " + spiceLevel; }
}

class PizzaItem extends MenuItem {
    private String crust;

    public PizzaItem(int code, String title, double cost, String crust) {
        super(code, title, cost);
        this.crust = crust;
    }

    @Override
    public String extraInfo() { return "Crust: " + crust; }
}

class Beverage extends MenuItem {
    private String temp;

    public Beverage(int code, String title, double cost, String temp) {
        super(code, title, cost);
        this.temp = temp;
    }

    @Override
    public String extraInfo() { return "Served: " + temp; }
}

class User {
    private String name;
    private String phone;

    public User(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    public String getName() { return name; }
    public String getPhone() { return phone; }
}

class Cart {
    private MenuItem item;
    private int quantity;
    private static final double VAT_RATE = 0.05;

    public Cart(MenuItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    public double calculateSubtotal() { return item.getCost() * quantity; }

    public void printReceipt(User user) {
        double subtotal = calculateSubtotal();
        double vat = subtotal * VAT_RATE;
        double grandTotal = subtotal + vat;

        System.out.println("\n********** OFFICIAL RECEIPT **********");
        System.out.println("Customer: " + user.getName());
        System.out.println("Phone:    " + user.getPhone());
        System.out.println("--------------------------------------");
        System.out.println("Item:     " + item.getTitle());
        System.out.println("Qty:      " + quantity);
        System.out.println("Subtotal: Tk " + subtotal);
        System.out.println("VAT(5%):  Tk " + vat);
        System.out.println("--------------------------------------");
        System.out.println("TOTAL:    Tk " + grandTotal);
        System.out.println("**************************************");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        MenuItem[] menu = {
            new BurgerItem(1, "Classic Beef", 325.0, "Mild"),
            new PizzaItem(2, "Cheesy Delight", 845.0, "Thin Crust"),
            new Beverage(3, "Fresh Lime", 95.0, "Chilled")
        };

        System.out.println("--- Welcome to QuickBite (v2.0) ---");
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();
        User customer = new User(name, phone);

        System.out.println("\n--- TODAY'S MENU ---");
        for (MenuItem m : menu) { m.display(); }

        System.out.print("\nEnter Product Code: ");
        int choice = sc.nextInt();
        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        MenuItem selected = null;
        for (MenuItem m : menu) {
            if (m.code == choice) {
                selected = m;
                break;
            }
        }

        if (selected != null && qty > 0) {
            Cart myCart = new Cart(selected, qty);
            myCart.printReceipt(customer);
        } else {
            System.out.println("Invalid selection or quantity!");
        }
        
        System.out.println("Thank you for your order!");
    }
}
