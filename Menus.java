import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Menus {
   

    public static void Punto1()
    {
        Scanner sc = new Scanner(System.in);
        Punto1 p = new Punto1();
        MetodosG met = new MetodosG();
        Stack<Datos> Pila = new Stack<>();
        Queue<Datos> Cola = new LinkedList<>();
  
        System.out.println("BIENVENIDO AL PUNTO 1");
        System.out.println("INGRESE EL TAMAÑO DE LA MATRIZ N * N");
        int n = sc.nextInt();
        Datos [][] M = new Datos[n][n];
        M = met.LlenarMatriz(M, n ,n);
        Pila = p.SumaF(Pila, M);
        Cola = p.SumaC(Cola, M);

        boolean continuar = true;
        int opc;
        
        while (continuar) {
            System.out.println();
            System.out.println("ELIJA UNA OPCIÓN");
            System.out.println("1. METODO PILA CON LA SUMA DE LAS FILAS DE LA MATRIZ");
            System.out.println("2. METODO COLA CON LA SUMA DE LAS COLUMNAS DE LA MATRIZ");
            System.out.println("3. METODO DONDE MUESTRE EL FACTORIAL DE LA DIMENSIÓN DE LA MATRIZ ");
            System.out.println("4. METODO COLA DONDE MUESTRE LOS NUMEROS ORDENADOS DE MAYOR A MENOR DE LA COLA ");
            System.out.println("5. SALIR");
            opc = sc.nextInt();
            switch (opc) {
                case 1: 
                    met.ImprimaPila(Pila);
                    break;
                 case 2:
                    Cola = p.SumaC(Cola, M);
                    met.ImprimaCola(Cola);
                    break;
                 case 3:
                    p.factorial(n);
                    break;
                case 4:
                    Cola = p.Ordenar(Cola);
                    met.ImprimaCola(Cola);
                    break;
                case 5:
                    continuar = false;
                    break;

                default:
                    System.out.println("OPCION INVALIDA");
                    break;
            }
        }


    }

     public static void Punto2()
    {
         System.out.println("DISPONIBLE PRONTO!!");
    }

     public static void Punto3()
    {
         System.out.println("DISPONIBLE PRONTO!!");
    }

     public static void Punto4()
    {
         System.out.println("DISPONIBLE PRONTO!!");
    }

     public static void Punto5()
    {
         System.out.println("DISPONIBLE PRONTO!!");
    }

     public static void Punto6()
    {
         System.out.println("DISPONIBLE PRONTO!!");
    }

     public static void Punto7()
    {
         System.out.println("DISPONIBLE PRONTO!!");
    }

     public static void Punto8()
    {
         System.out.println("DISPONIBLE PRONTO!!");
    }

     public static void Punto9()
    {
         System.out.println("DISPONIBLE PRONTO!!");
    }

     public static void Punto10()
    {
         System.out.println("DISPONIBLE PRONTO!!");
    }

     public static void Punto11()
    {
         System.out.println("DISPONIBLE PRONTO!!");
    }

     public static void Punto12()
    {
         System.out.println("DISPONIBLE PRONTO!!");
    }

     public static void Punto13()
    {
         System.out.println("DISPONIBLE PRONTO!!");
    }

     public static void Punto14()
    {
         System.out.println("DISPONIBLE PRONTO!!");
    }

     public static void Punto15()
    {
         System.out.println("DISPONIBLE PRONTO!!");
    }

     public static void Punto16()
    {
         System.out.println("DISPONIBLE PRONTO!!");
    }
}
