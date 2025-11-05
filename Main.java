public class Main {
    public static void main(String[] args) {
        int a = 2;
        int b = 3;                

        int resultatMultiplication = Operation.multiplication(a, b);
        
        int resultatSoustraction = Operation.soustraire(a, b);
        
        int resultatAddition = Operation.additionner(a, b);
        
        System.out.println(a + " * " + b + " = " + resultatMultiplication);
        System.out.println(a + " - " + b + " = " + resultatSoustraction);
        System.out.println(a + " + " + b + " = " + resultatAddition);
	System.out.println("bienvenue");
   }
}
