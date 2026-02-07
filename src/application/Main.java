package application;

public class Main {


    public static void main(String[] args) {
        System.out.println("Hello, ");
        String name;
        int age;
        boolean male;
        int birthYear;
        // this is a constant variable (final)

        name = "Luis";
        age = 30;
        male = true;

        System.out.println("Mi name is " + name);
        System.out.println("I am " + age + "years old");
        System.out.println("Am I male? " + male);

        final int CURRENTYEAR = 2026;

        int currentYear = 2026;
        int birthYear = 1996;
        int calculatedAge = currentYear - birthYear;
        System.out.println("calculated age: " + calculatedAge);

        for (int i = 1; i <= 10; i++) {
            System.out.println("Iteration: " + i);
        }
    }
}
