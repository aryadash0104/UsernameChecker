public class Main {

    public static void main(String[] args) {

        UsernameChecker checker = new UsernameChecker();

        // Register some usernames
        checker.registerUsername("john_doe", 1);
        checker.registerUsername("admin", 2);

        // Check availability
        System.out.println("Is 'john_doe' available? " +
                checker.checkAvailability("john_doe"));

        System.out.println("Is 'jane_smith' available? " +
                checker.checkAvailability("jane_smith"));

        // Suggest alternatives
        System.out.println("\nSuggestions for 'john_doe':");
        String[] suggestions = checker.suggestAlternatives("john_doe");
        for (String s : suggestions) {
            System.out.println(s);
        }

        // Check some usernames multiple times to increase attempt count
        checker.checkAvailability("admin");
        checker.checkAvailability("admin");
        checker.checkAvailability("admin");

        // Most attempted username
        System.out.println("\nMost Attempted Username: " +
                checker.getMostAttempted());
    }
}