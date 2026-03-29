import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Punto1 {
    


    public Stack<Datos> SumaF(Stack<Datos> Pila, Datos[][] M)
    {
        int con;

        for (int i = 0; i < M.length; i++) {
            con = 0;
            for (int j = 0; j < M.length; j++) {
                con = con + M[i][j].getNumero();
            }
            Datos o = new Datos();
            o.setNumero(con);
            Pila.push(o);
        }
        return Pila;
    }

    public Queue<Datos> SumaC(Queue<Datos> Cola, Datos[][] M)
    {
        int con, n = Cola.size();

        for (int i = 0; i < n; i++) {
            Cola.remove();
        }
 
        for (int i = 0; i < M.length; i++) {
            con = 0;
            for (int j = 0; j < M.length; j++) {
                con = con + M[j][i].getNumero();
            }
            Datos o = new Datos();
            o.setNumero(con);
            Cola.add(o);
        }
        return Cola;
    }
    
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

    public void factorial(int n)
    {
        int con = 1, suma = 1;
        while (con <= n) {
            suma = suma * con;
            con++;
        }

        System.out.println("EL FACTORIAL ES " + suma);
    }
}
