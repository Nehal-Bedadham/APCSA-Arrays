/* Activity 3.1.2 */
public class TraverseBackwards {
    public static void main(String[] args) {
        int[] goals = {1, 2, 0, 3, 2, 4, 2, 1, 0, 2, 0, 1, 3, 2};
        System.out.println("Step 7 - All goals backwards:");
        for (int i = goals.length - 1; i >= 0; i--) {
            System.out.println("Game " + (i + 1) + ": " + goals[i]);
        }
        System.out.println("Step 8 - Every other goal backwards:");
        for (int i = goals.length - 1; i >= 0; i -= 2) {
            System.out.println("Game " + (i + 1) + ": " + goals[i]);
        }
    }
}
