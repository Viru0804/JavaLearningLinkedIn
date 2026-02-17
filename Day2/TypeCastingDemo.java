public class TypeCastingDemo {
    public static void main(String[] args) {
        int number = 10;
        double converted = number; // implicit casting

        double decimal = 9.7;
        int convertedInt = (int) decimal; // explicit casting

        System.out.println("Implicit Casting: " + converted);
        System.out.println("Explicit Casting: " + convertedInt);
    }
}
