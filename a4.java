import java.util.Random;
import java.util.Arrays;

class Dice implements Comparable<Dice> {

    private int sides;
    private String [] faces;
    private String value;

    private static final Random random = new Random();

    public Dice(Dice other) {
        this.sides = other.sides;
        this.faces = Arrays.copyOf(other.faces, other.faces.length);
        this.value = other.value;
    }

    Dice(int sides, String[] faces) {
        this.sides = sides;
        this.faces = faces;
        this.value = faces[random.nextInt(this.sides)];
    }

    Dice(int sides, String[] faces, String value) {
        this.sides = sides;
        this.faces = faces;
        this.value = value;
    }

    @Override
    public int compareTo(Dice other) {
        return this.value.compareTo(other.value); // dictionary order
    }

    public Dice copy() {
        
        return new Dice(this.sides, Arrays.copyOf(this.faces, this.faces.length), this.value);
    }

    public static Dice create() {
        Dice factory_dice = new Dice(6, new String[] {"1", "2", "3", "4", "5", "6"});

        return factory_dice;
    }

    public void roll() {

        this.value = this.faces[random.nextInt(this.sides)];
    }

    public String getValue(){

        return this.value;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Dice dice = (Dice) obj;
        return this.value.equals(dice.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }

    @Override
    public String toString() {

        return "Faces: " + String.join(", ", this.faces) + " Value: " + value;
    }
}

class a4 {
    public static void main(String args[]) {

            System.out.println("Creating standard die:");
        Dice d1 = Dice.create();
        System.out.println(d1);

        System.out.println("Copying die:");
        Dice d2 = new Dice(d1);
        System.out.println(d2);

        System.out.println("Rolling both dice:");
        for (int i = 0; i < 5; i++) {
            d1.roll();
            d2.roll();

            System.out.println("d1: " + d1.getValue());
            System.out.println("d2: " + d2.getValue());

            int cmp = d1.compareTo(d2);
            if (cmp > 0) System.out.println("d1 > d2");
            else if (cmp < 0) System.out.println("d1 < d2");
            else System.out.println("d1 == d2");
        }
    }
}

