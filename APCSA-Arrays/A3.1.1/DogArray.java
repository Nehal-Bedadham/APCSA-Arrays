/* Activity 3.1.1 */
public class DogArray {
    public static void main(String[] args) {
        Dog[] myDogs = {new Dog("Max"), new Dog("Buddy"), new Dog("Charlie")};
        Dog[] neighborsDogs = new Dog[2];
        System.out.println("Step 20 - Before assignment: " + neighborsDogs[0] + ", " + neighborsDogs[1]);
        neighborsDogs[0] = new Dog("Rocky");
        neighborsDogs[1] = new Dog("Cooper");
        System.out.println("Step 22 - Neighbors' dogs: " + neighborsDogs[0] + " and " + neighborsDogs[1]);
        // Step 23: A String cannot be stored in a Dog array.
        // Dog[] friendsDogs = {new Dog("Lady"), new String("Tramp")};
        Dog[] friendsDogs = {new Dog("Lady"), new Dog("Tramp")};
        System.out.println(friendsDogs[0] + " and " + friendsDogs[1]);
        // Step 26: an initializer list alone cannot reassign an existing array.
        // neighborsDogs = {new Dog("Cinnamon"), new Dog("Mocha")};
        // Step 28: the array has length 2, so index 2 is outside its bounds.
        // neighborsDogs[2] = new Dog("Cocoa");
        // Step 30: this creates a new array with null references, losing the previous values.
        // neighborsDogs = new Dog[3];
        // System.out.println(neighborsDogs[0].getName());
        // System.out.println(neighborsDogs[1].getName());
        myDogs[2] = null;
    }
}
