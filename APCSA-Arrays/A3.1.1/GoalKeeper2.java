/* Activity 3.1.1 */
public class GoalKeeper2 {
    public static void main(String[] args) {
        int[] ourGoals = new int[28];
        System.out.println("Step 6 - Game 6: " + ourGoals[5]);
        // Step 7: an uninitialized local array reference cannot be read.
        // int[] theirGoals;
        // System.out.println(theirGoals);
        int[] theirGoals = new int[ourGoals.length];
        System.out.println("Step 8 - Array length: " + theirGoals.length);
        ourGoals[0] = 3;
        theirGoals[0] = 1;
        System.out.println("Step 9 - Our goals: " + ourGoals[0]);
        System.out.println("Step 9 - Their goals: " + theirGoals[0]);
    }
}
