public class HelloApp {
    public static void main(String[] args) {
        // UC4: Handle multiple names or default to "World"
        if (args.length > 0) {
            // Loop through every name provided in the terminal
            for (String name : args) {
                System.out.println("Hello, " + name + "!");
            }
        } else {
            // Default message if the array is empty
            System.out.println("Hello, World!");
        }
    }
}