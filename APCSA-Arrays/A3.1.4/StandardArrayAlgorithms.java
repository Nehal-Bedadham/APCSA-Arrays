/* Activity 3.1.4 */
import java.util.Arrays;
public class StandardArrayAlgorithms {
    public static void main(String[] args) {
        int[] goals = {1, 2, 0, 3, 2, 4, 2, 1, 0, 2, 0, 1, 3, 2};
        // Calculate sum and decimal average.
        int sum = 0;
        for (int i = 0; i < goals.length; i++) sum += goals[i];
        double average = (double) sum / goals.length;
        System.out.println("Step 2 - All goals: " + sum + ", Average: " + average);
        // Find the highest and lowest values in one traversal.
        int max = goals[0], min = goals[0];
        for (int i = 1; i < goals.length; i++) {
            if (goals[i] > max) max = goals[i];
            if (goals[i] < min) min = goals[i];
        }
        System.out.println("Steps 4-5 - Max: " + max + ", Min: " + min);
        Player[] players = {new Player("Alex", 12), new Player("Aiden", 13),
            new Player("Bobbie", 15), new Player("Blaine", 19),
            new Player("Chris", 15), new Player("Charlie", 17)};
        Player[] younger = {new Player("Alex", 12), new Player("Aiden", 13),
            new Player("Bobbie", 15), new Player("Blaine", 18),
            new Player("Chris", 15), new Player("Charlie", 17)};
        // Test if any player is over 18.
        System.out.println("Steps 9-10 - Over 18 test 1: " + anyOver18(players));
        System.out.println("Steps 9-10 - Over 18 test 2: " + anyOver18(younger));
        // Test whether all players are younger than 21.
        System.out.println("Under 21 test 1: " + allUnder21(players));
        Player[] older = {new Player("Alex", 12), new Player("Charlie", 21)};
        System.out.println("Under 21 test 2: " + allUnder21(older));
        // Count all players with the selected age.
        System.out.println("Age 15 test 1: " + count15(players));
        System.out.println("Age 15 test 2: " + count15(older));
        // Print each adjacent pair of players.
        System.out.println("Step 18 - Player pairs:");
        for (int i = 0; i < players.length - 1; i += 2)
            System.out.println(players[i].getName() + " and " + players[i + 1].getName());
        // Rotate an array left by one element.
        String[] left = {"A", "B", "C", "D", "E", "F"};
        for (int i = 0; i < left.length - 1; i++) {
            String temp = left[i]; left[i] = left[i + 1]; left[i + 1] = temp;
        }
        System.out.println("Step 19 - Left: " + Arrays.toString(left));
        // Rotate an array right by one element.
        String[] right = {"A", "B", "C", "D", "E", "F"};
        for (int i = right.length - 1; i > 0; i--) {
            String temp = right[i - 1]; right[i - 1] = right[i]; right[i] = temp;
        }
        System.out.println("Step 21 - Right: " + Arrays.toString(right));
        // Reverse all elements by exchanging opposite positions.
        String[] reversed = {"A", "B", "C", "D", "E", "F"};
        for (int i = 0; i < reversed.length / 2; i++) {
            int opposite = reversed.length - 1 - i;
            String temp = reversed[i]; reversed[i] = reversed[opposite]; reversed[opposite] = temp;
        }
        System.out.println("Step 23 - Reversed: " + Arrays.toString(reversed));
        // Duplicate-name algorithm practice; adapt to the actual FRQ signature.
        System.out.println("Duplicate names: " + checkForDups(players));
        Player[] repeated = {new Player("Alex"), new Player("Alex")};
        System.out.println("Duplicate names test: " + checkForDups(repeated));
    }
    public static boolean anyOver18(Player[] players) {
        boolean found = false;
        for (Player p : players) if (p.getAge() > 18) found = true;
        return found;
    }
    public static boolean allUnder21(Player[] players) {
        boolean allHaveValue = true;
        for (Player p : players) if (p.getAge() >= 21) allHaveValue = false;
        return allHaveValue;
    }
    public static int count15(Player[] players) {
        int count = 0;
        for (Player p : players) if (p.getAge() == 15) count++;
        return count;
    }
    // Determine whether the name at an index appears at another index.
    public static boolean isDuplicate(Player[] players, int index) {
        for (int i = 0; i < players.length; i++) {
            if (i != index && players[i].getName().equals(players[index].getName())) return true;
        }
        return false;
    }
    // Determine whether any name is duplicated.
    public static boolean checkForDups(Player[] players) {
        for (int i = 0; i < players.length; i++) if (isDuplicate(players, i)) return true;
        return false;
    }
}
