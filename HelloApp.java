public class HelloApp {
    public static void main(String[] args) {

        // If no arguments → default message
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            String result = "Hello ";

            // Enhanced for loop to add names
            for (String name : args) {
                result += name + ", ";
            }

            // Remove last ", " using substring
            result = result.substring(0, result.length() - 2);

            // Add exclamation mark
            result += "!";

            System.out.println(result);
        }
    }
}