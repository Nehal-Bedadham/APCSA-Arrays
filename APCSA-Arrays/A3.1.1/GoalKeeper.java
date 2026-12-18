/* Activity 3.1.1 */
public class GoalKeeper {
    public static void main(String[] args) {
        int[] goals = {1, 2, 0, 3, 2, 4, 2, 1, 0, 2, 0, 1, 3, 2};
        System.out.println("Step 2 - Game 6: " + goals[5]);
        goals[2] = 1;
        System.out.println("Step 3 - Game 3: " + goals[2]);
        // Step 5: a one-element array would make goals[5] invalid.
        // int[] goals = {1};
    }
}
