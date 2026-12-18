/* Activity 3.1.3 */
public class PetSimulator {
    public static void main(String[] args) {
        Pet[] pets = new Pet[10];
        pets[0] = new Pet("Milo", Pet.CAT);
        pets[1] = new Pet("Luna", Pet.CAT);
        pets[2] = new Pet("Buddy", Pet.DOG);
        pets[3] = new Pet("Rocky", Pet.DOG);
        for (Pet p : pets) if (p != null) p.feed();
        for (Pet p : pets) if (p != null) p.setOwner("Nehal");
        for (Pet p : pets) if (p != null && p.getType() == Pet.DOG) { p.makeNoise(); p.walk(); }
        for (Pet p : pets) if (p != null && p.getType() == Pet.CAT) p.makeNoise();
        for (Pet p : pets) if (p != null) p.giveTreat();
        for (Pet p : pets) if (p != null && p.getType() == Pet.CAT) p.groom();
        for (Pet p : pets) if (p != null) p.play();
        for (Pet p : pets) if (p != null) { p.sleep(); p.feed(); }
        System.out.println("--- MY PETS ---");
        for (Pet p : pets) if (p != null) System.out.println(p);
        pets[4] = new Pet("Coco", Pet.DOG);
        pets[5] = new Pet("Bella", Pet.CAT);
        for (Pet p : pets) if (p != null && p.getOwner() == null) p.setOwner("Alex");
        System.out.println("--- MY PETS ---");
        for (Pet p : pets) if (p != null) System.out.println(p);
    }
}
