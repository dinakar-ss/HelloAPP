public class HelloApp {

    public static void main(String[] args) {

        String names = "World";

        // Check if command-line arguments are provided
        if (args.length > 0) {
            names = String.join(", ", args);
        }

        // Display greeting
        System.out.println("Hello, " + names + "!");
    }
}