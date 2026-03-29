public class HelloApp {

    public static void main(String[] args) {

        // Check if arguments are provided
        if (args.length > 0) {

            StringBuilder nameBuilder = new StringBuilder();

            // Append each name with ", "
            for (String name : args) {
                nameBuilder.append(name).append(", ");
            }

            // Remove trailing ", "
            String result = nameBuilder.substring(0, nameBuilder.length() - 2);

            // Display output
            System.out.println("Hello, " + result + "!");
        } 
        else {
            // No arguments case
            System.out.println("Hello, World!");
        }
    }
}