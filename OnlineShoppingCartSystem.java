import java.util.ArrayList;
public class OnlineShoppingCartSystem {

    public static void main(String[] args) {

        Cart cart = new Cart();

        Product p1 = new Electronics(101, "Laptop", 50000);
        Product p2 = new Electronics(102, "Headphones", 2000);

        Product p3 = new Clothing(201, "Jacket", 3000);
        Product p4 = new Clothing(202, "T-Shirt", 1000);

        cart.addProduct(p1);
        cart.addProduct(p2);
        cart.addProduct(p3);
        cart.addProduct(p4);

        cart.showCart();
    }
}
abstract class Product {
    protected int id;
    protected String name;
    protected double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    abstract double getDiscount();

    double finalPrice() {
        return price - getDiscount();
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Discount: " + getDiscount());
        System.out.println("Final Price: " + finalPrice());
        System.out.println("-----------------------");
    }
}
interface Discountable {
    double getDiscount();
}
class Electronics extends Product implements Discountable {

    Electronics(int id, String name, double price) {
        super(id, name, price);
    }

    public double getDiscount() {
        return price * 0.10;
    }
}
class Clothing extends Product implements Discountable {

    Clothing(int id, String name, double price) {
        super(id, name, price);
    }

    public double getDiscount() {
        return price * 0.20;
    }
}

class Cart {

    ArrayList<Product> products = new ArrayList<>();

    void addProduct(Product p) {
        products.add(p);
        System.out.println(p.name + " added to cart.");
    }

    void showCart() {

        double total = 0;

        System.out.println("\n===== CART ITEMS =====");

        for(Product p : products) {
            p.display();
            total += p.finalPrice();
        }

        System.out.println("Total Bill: " + total);
    }
}