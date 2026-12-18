/* Activity 3.1.3 */
public class CatCollection {
    public static void main(String[] args) {
        Cat[] cats = {new Cat("Fluffy"), new Cat("Freckles"), new Cat("Boots")};
        // Assigning to the enhanced loop variable does not replace the array element.
        System.out.println("Original prediction test:");
        for (Cat c : cats) {
            if (c.getName().equals("Boots")) c = new Cat("Kitty");
        }
        for (Cat c : cats) System.out.println(c);
        // The setter changes the object without changing its identity.
        System.out.println("Step 7 - Name change:");
        for (Cat c : cats) {
            if (c.getName().equals("Boots")) {
                int before = System.identityHashCode(c);
                c.setName("Kitty");
                System.out.println("Step 8 - Identity before: " + before);
                System.out.println("Step 8 - Identity after:  " + System.identityHashCode(c));
            }
            System.out.println(c.getName());
        }
        System.out.println("Step 10 - Birthday:");
        for (Cat c : cats) {
            c.setAge(2);
            System.out.println(c.getName() + ": " + c.getAge() + " years old");
        }
    }
}
