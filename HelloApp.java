public class HelloApp {
    public static void main(String[] args) {
        // UC6: Handle multiple names using substring to clean the output
        if (args.length > 0) {
            StringBuilder names = new StringBuilder();
            
            // Use enhanced for loop to add each name and a comma
            for (String name : args) {
                names.append(name).append(", ");
            }

            // Remove the trailing delimiter (the last ", ")
            // substring(0, length - 2) removes the last 2 characters
            String finalNames = names.substring(0, names.length() - 2);
            
            System.out.println("Hello, " + finalNames + "!");
        } else {
            System.out.println("Hello, World!");
        }
    }
}