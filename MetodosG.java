import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;
public class MetodosG {
    
    // 1, 5, 6
    public Datos[][] LlenarMatriz(Datos[][] M, int n, int m)
    {
        Scanner sc = new Scanner(System.in);
        Validaciones v = new Validaciones();
        System.out.println("A CONTNINUCACIÓN LLENAREMOS LA MATRIZ");
        int con = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                con++;
                Datos o = new Datos();
                System.out.println("INGRESE EL DATO N° " + con);
                o.setNumero(v.ValidarEntero(sc));
                M[i][j] = o;
            }
        }
        return M;
    }
      
    // 1, 7, 9, 13, 14
    public Stack<Datos> LlenarPila(Stack<Datos> Pila, int sw){
        int n = Pila.size();
        Scanner sc = new Scanner(System.in);
        Validaciones v = new Validaciones();


        boolean continuar = true;
        int con = 1;
        while (continuar) {
            System.out.println("INGRESE EL NUMERO N° " + con);
            Datos o = new Datos();
            if(sw == 1)
            {
            o.setCaracter(sc.next().charAt(0));
            }
            else
            {
            o.setNumero(v.ValidarEntero(sc));
            }
            Pila.push(o);

            System.out.println("¿DESEA INGRESAR OTRO DATO?");
            System.out.println("1. SI");
            System.out.println("2. NO");
            int opc = v.ValidarEntero(sc);
            opc = v.ValidarRango(1, 2, opc);
            con++;
            if(opc == 2)
                continuar = false;
            

        }
        return Pila;
    }

     // 1, 6,
    public Stack<Datos> PSumaFYC(Stack<Datos> Pila, Datos[][] M, int n, int m, int sw)
    {
        int con, l = Pila.size();
        int k, s;
        for (int i = 0; i < l; i++) {
            Pila.pop();
        }

        for (int i = 0; i < n; i++) {
            con = 0;
            for (int j = 0; j < m; j++) {
                  if(sw == 0)
                 {
                    k = i;
                    s = j;
                 }
                 else{
                    k= j;
                    s = i;
                 }
                
                con = con + M[k][s].getNumero();
            }
            Datos o = new Datos();
            o.setNumero(con);
            Pila.push(o);
        }
        return Pila;
    }

    // 1
    public Queue<Datos> CSumaFYC(Queue<Datos> Cola, Datos[][] M,int n, int m, int sw)
    {
        int con, l = Cola.size();
        int k, s;
        for (int i = 0; i < l; i++) {
            Cola.remove();
        }
 
        for (int i = 0; i < n; i++) {
            con = 0;
            for (int j = 0; j < m; j++) {
                 if(sw == 0)
                 {
                    k = i;
                    s = j;
                 }
                 else{
                    k= j;
                    s = i;
                 }

                con = con + M[k][s].getNumero();
            }
            Datos o = new Datos();
            o.setNumero(con);
            Cola.add(o);
        }
        return Cola;
    }

    // 1 , 5.1, 
    public int factorial(int n)
    {
       int f;
       int con = 1, suma = 1;

       while (con <= n) {
        suma*= con;
        con++;
       }

       if(n == 0)
       {
        f = 0;
       }
       else
       {
        f = suma;
       }
        return f;
    }

    // 6.1, 8.1
    public double Promedio(int numero, int n)
    {
        double num;
        num = (double)numero / n;
        return num;
    }
    // 6.1, 7.1

    public double Raiz(int numero, double l, int s)
    {
        double num;
        num = Math.pow(numero, l/s);
        return num;
    }

    // 8.1
    public Datos[] MultiplicarM(Datos[][] m1, Datos[][] m2, Datos[] Vector, int n, int m,int k)
    {
        int con1 = 0, con3 = 0, suma;
        while (con1 < m) {

            for (int i = 0; i < n; i++) {
                suma = 0;
                for (int j = 0; j < k; j++) {
                suma = suma + (m1[con1][j].getNumero() * m2[j][i].getNumero());
                }
                Datos o = new Datos();
                o.setNumero(suma);
                Vector[con3] = o;
                con3++;
            }
            con1++;
        }
        return Vector;
    }
     // 1, 14.1
       public Queue<Datos> Ordenar(Queue<Datos> Cola)
    {
        int n = Cola.size();
        Datos[] Vector = new Datos[n];
        Datos aux;
        for (int i = 0; i < n; i++) {
            Vector[i] = Cola.remove();
        }
    
        for (int i = 0; i < Vector.length; i++) {
           for (int j = i; j < Vector.length; j++) {

                 if(Vector[i].getNumero() < Vector[j].getNumero())
                    {
                        aux = Vector[i];
                        Vector[i] = Vector[j];
                        Vector[j] = aux;
                    }            
           }
        }
     
        for (int i = 0; i < Vector.length; i++) {
            Cola.add(Vector[i]);
        }
         return Cola;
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
