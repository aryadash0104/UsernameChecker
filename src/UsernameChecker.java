import java.util.HashMap;
import java.util.Map;

public class UsernameChecker {

    private Map<String, Integer> usernameMap;
    private Map<String, Integer> attemptCount;

    public UsernameChecker() {
        usernameMap = new HashMap<>();
        attemptCount = new HashMap<>();
    }

    // Check if username is available
    public boolean checkAvailability(String username) {
        recordAttempt(username);
        return !usernameMap.containsKey(username);
    }

    // Record how many times a username was attempted
    private void recordAttempt(String username) {
        attemptCount.put(username, attemptCount.getOrDefault(username, 0) + 1);
    }

    // Register a username (simulate taking it)
    public void registerUsername(String username, int userId) {
        usernameMap.put(username, userId);
    }

    // Suggest 3 alternative usernames
    public String[] suggestAlternatives(String username) {
        String[] suggestions = new String[3];
        int count = 0;
        int i = 1;

        while (count < 3) {
            String newName = username + i;
            if (!usernameMap.containsKey(newName)) {
                suggestions[count] = newName;
                count++;
            }
            i++;
        }

        return suggestions;
    }

    // Get the most attempted username
    public String getMostAttempted() {
        String mostAttempted = null;
        int max = 0;

        for (Map.Entry<String, Integer> entry : attemptCount.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                mostAttempted = entry.getKey();
            }
        }

        return mostAttempted;
    }
}