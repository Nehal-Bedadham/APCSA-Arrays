/* Activity 3.1.2 */
public class TraversingWithWhile {
    public static void main(String[] args) {
        int[] goals = {1, 2, 0, 3, 2, 4, 2, 1, 0, 2, 0, 1, 3, 2};
        int i = 0;
        while (i < goals.length) {
            System.out.println("Game " + (i + 1) + ": " + goals[i]);
            i++;
        }
        System.out.println("Step 10 - Before first zero:");
        i = 0;
        while (i < goals.length && goals[i] >= 1) {
            System.out.println("Game " + (i + 1) + ": " + goals[i]);
            i++;
        }
        System.out.println("Step 11 - While score is zero:");
        i = 0;
        while (i < goals.length && goals[i] == 0) {
            System.out.println("Game " + (i + 1) + ": " + goals[i]);
            i++;
        }
        System.out.println("Loop ended after " + i + " iterations.");
    }
}
