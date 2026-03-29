import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class MetodosG {
        public Datos[][] LlenarMatriz(Datos[][] M, int n1, int n2)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("A CONTNINUCACIÓN LLENAREMOS LA MATRIZ");
        int con = 0;
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < n2; j++) {
                con++;
                Datos o = new Datos();
                System.out.println("INGRESE EL DATO N° " + con);
                o.setNumero(sc.nextInt());
                M[i][j] = o;
            }
        }
        return M;
    }

    public void ImprimaPila(Stack<Datos> pila){
     for (Datos o : pila) {
        System.out.print(o.getNumero() + " ");
     }

     System.out.println();
    }

    public void ImprimaCola(Queue<Datos> Cola)
    {
        for (Datos o : Cola) {
            System.out.print(o.getNumero() + " ");
        }

        System.out.println();
    }
}
