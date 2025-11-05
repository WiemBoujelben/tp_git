public class Main {
    public static void main(String[] args) {
        // Test multiplication
        System.out.println("Multiplication tests:");
        System.out.println("5 * 3 = " + Operation.multiplication(5, 3));
        System.out.println("2 * 8 = " + Operation.multiplication(2, 8));

        // Test division
        System.out.println("\nDivision tests:");
        System.out.println("10 / 2 = " + Operation.division(10, 2));
        System.out.println("9 / 4 = " + Operation.division(9, 4));

        // Additional tests from master branch
        int a = 2;
        int b = 3;

        int resultatMultiplication = Operation.multiplication(a, b);
        int resultatSoustraction = Operation.soustraire(a, b);
        int resultatAddition = Operation.additionner(a, b);

        System.out.println(a + " * " + b + " = " + resultatMultiplication);
        System.out.println(a + " - " + b + " = " + resultatSoustraction);
        System.out.println(a + " + " + b + " = " + resultatAddition);
        
        System.out.println("aurevoir");
    }
}
