import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        boolean q = false;
        Scanner a = new Scanner(System.in);
        ShoppingCart cart = new ShoppingCart();
        while(!q){
            System.out.println("Enter operation: (add/remove/show_cart/checkout&quit)");
            String operation = a.nextLine();
            

            switch(operation.toLowerCase()) {
                case "add":
                    System.out.println("Enter item name:");
                    String name = a.nextLine();
                    System.out.println("Enter item price:");
                    double price = a.nextDouble();
                    a.nextLine(); 
                    try {
                        Item item = new Item(name, price);
                        cart.addItem(item);
                        System.out.println("Item added: " + name + " - $" + price);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "remove":
                    System.out.println("Enter item name to remove:");
                    String removeName = a.nextLine();
                    cart.removeItem(removeName);
                    break;
                case "show_cart":
                    cart.showCart();
                    break;
                case "checkout&quit":
                    cart.showCart();
                    System.out.println("Thank you for shopping with us!");
                    q = true;
                    break;
                default:
                    System.out.println("Invalid operation. Please try again.");
            }
        }
        a.close();
    }
}
