/* Activity 3.1.1 */
public class Partners {
    public static void main(String[] args) {
        String[] days = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
        String[] partners = new String[7];
        System.out.println("Step 13 - Initial partner: " + partners[0]);
        partners[1] = "Alex";
        partners[3] = "Sam";
        partners[5] = "Ryan";
        System.out.println("Step 15 - My partners:");
        System.out.println(days[1] + ": " + partners[1]);
        System.out.println(days[3] + ": " + partners[3]);
        System.out.println(days[5] + ": " + partners[5]);
        String[] friendPartners = partners;
        System.out.println("Step 17 - Friend's partners:");
        System.out.println(friendPartners[1]);
        System.out.println(friendPartners[3]);
        System.out.println(friendPartners[5]);
        partners[1] = "Jordan";
        System.out.println("Step 18 - Updated partner: " + friendPartners[1]);
    }
}
