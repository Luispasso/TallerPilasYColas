import java.util.Scanner;

public class Validaciones {
    Scanner sc = new Scanner(System.in);

    public int ValidarEntero(Scanner sc)
    {
        while(!sc.hasNextInt())
        {
            System.out.println("POR FAVOR DIGITE UNA OPCIÓN CORRECTA");
            sc.nextLine();
        }
        return sc.nextInt();
    }

    public int ValidarRango(int n1, int n2, int num)
    {
        while (num < n1 || num > n2) {
            System.out.println("INGRESE UNA OPCIÓN VALIDA");
            num = ValidarEntero(sc);
        }
        return num;
    }
    
    public double ValidarDecimal(Scanner sc)
    {
        while(!sc.hasNextDouble())
        {
            System.out.println("POR FAVOR DIGITE UNA OPCIÓN CORRECTA");
            sc.nextLine();
        }
        return sc.nextDouble();
    }
}
