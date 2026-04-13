public class HelloApp {
    public static void main(String[] args) {
        // UC7: Use String.join() for efficient concatenation
        if (args.length > 0) {
            // join() takes a delimiter (", ") and the array of names
            String finalNames = String.join(", ", args);
            
            System.out.println("Hello, " + finalNames + "!");
        } else {
            System.out.println("Hello, World!");
        }
    }
}