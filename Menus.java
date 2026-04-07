import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Menus {
   

    public static void Punto1()
    {
        Scanner sc = new Scanner(System.in);
        Puntos p = new Puntos();
        MetodosG met = new MetodosG();
        Validaciones v = new Validaciones();
        Stack<Datos> Pila = new Stack<>();
        Queue<Datos> Cola = new LinkedList<>();
  
        System.out.println("BIENVENIDO AL PUNTO 1");
        System.out.println("INGRESE EL TAMAÑO DE LA MATRIZ N * N");
        int n = v.ValidarEntero(sc);
        Datos [][] M = new Datos[n][n];
        M = met.LlenarMatriz(M, n ,n);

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
            opc = v.ValidarEntero(sc);
            switch (opc) {
                case 1: 
                    Pila = met.PSumaFYC(Pila, M, n, n, 0);
                    System.out.println("RESULTADOS");
                    met.ImprimaPila(Pila);
                    break;
                 case 2:
                    Cola = met.CSumaFYC(Cola, M, n, n, 1);
                    System.out.println("RESULTADOS");
                    met.ImprimaCola(Cola);
                    break;
                 case 3:
                    int f = met.factorial(n);
                    System.out.println("EL FACTORIAL ES: " + f);
                    break;
                case 4:
                    Cola = met.CSumaFYC(Cola, M, n, n, 1);
                    Cola = met.Ordenar(Cola);
                    System.out.println("RESULTADOS");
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
         
         Scanner sc = new Scanner(System.in);
         Puntos p = new Puntos();
         System.out.println("BIENVENIDO AL PUNTO 2");
         System.out.println("INGRESE LA CADENA DE CARACTER");
         String Cadena = sc.nextLine();
         p.invertir(Cadena);
    }

     public static void Punto3()
    {
         Scanner sc = new Scanner(System.in);
         MetodosG met = new MetodosG();
         Puntos p = new Puntos();
         Validaciones v = new Validaciones();
         Stack<Datos> Pila = new Stack<>();
         boolean continuar = true;
         System.out.println("BIENVENIDO AL PUNTO 3");
         while (continuar) {
             System.out.println();
             System.out.println("ELIJA UNA OPCIÓN");
             System.out.println("1. INGRESAR NUEVO NUMERO");
             System.out.println("2. VALIDAR SI EL NUMERO ES NEGATIVO REEMPLAZARLO POR 0");
             System.out.println("3. SI EL NUMERO ESTÁ ENTRE 8 Y 20 REEMPLAZARLO POR 50");
             System.out.println("4. SI EL NUMERO ES MAYOR QUE 60 Y MENOR QUE 62 REEMPLAZARLO POR 100");
             System.out.println("5. SALIR");
             int opc = v.ValidarEntero(sc);

             switch (opc) {
               case 1:
                    Pila = met.LlenarPila(Pila,0);
                    System.out.println();
                    System.out.println("ESTOS SON LOS DATOS REGISTRADOS:");
                    met.ImprimaPila(Pila);
                    break;
               case 2:
                    Pila = p.Modificar(Pila, 2);
                    System.out.println("ESTOS SON LOS DATOS ACTUALIZADOS:");
                    met.ImprimaPila(Pila);
                    break;
               case 3:
                    Pila = p.Modificar(Pila, 3);
                    System.out.println("ESTOS SON LOS DATOS ACTUALIZADOS:");
                    met.ImprimaPila(Pila);
                    break;
               case 4:
                    Pila = p.Modificar(Pila, 4);
                    System.out.println("ESTOS SON LOS DATOS ACTUALIZADOS:");
                    met.ImprimaPila(Pila);
                    break;
               case 5:
                    continuar = false;
                    break;
               default:
                    System.out.println("INGRESE UNA OPCIÓN VALIDA");
                    break;
             }
         }
    }

     public static void Punto4()
    {
     Scanner sc = new Scanner(System.in);
     Puntos p = new Puntos();
     MetodosG met = new MetodosG();
     Validaciones v = new Validaciones();
     System.out.println("BIENVENIDO AL PUNTO 4");
     boolean continuar = true;
     Stack<Datos> Pila = new Stack<>();
     while (continuar) {
          System.out.println();
          System.out.println("ELIJA UNA OPCIÓN");
          System.out.println("1. INGRESAR NUEVO DATO");
          System.out.println("2. BUSCAR DATO");
          System.out.println("3. SALIR");
          int opc = v. ValidarEntero(sc);

          switch (opc) {
               case 1:
                    Pila = met.LlenarPila(Pila, 1);
                    break;
               case 2:
                    Pila = p.Punto4(Pila);
                    break;
               case 3:
                    System.out.println("GRACIAS!!");
                    continuar = false;
                    break;
               default:
                    System.out.println("OPCIÓN INVALIDA");
                    break;
          }
     }
    }

     public static void Punto5()
    {
         Scanner sc = new Scanner(System.in);
         System.out.println("BIENVENIDO AL PUNTO 5");
         System.out.println("DIGITE EL TAMAÑO DEL VECTOR");
         Validaciones v = new Validaciones();
         MetodosG met = new MetodosG();
         Puntos p = new Puntos();
         int n = v.ValidarEntero(sc);
         
         Datos[][] Vector = new Datos[1][n];
         Vector = met.LlenarMatriz(Vector, 1, n);

         Stack<Datos> Pila = new Stack<>();
         Pila = p.Factorial5(Pila, Vector, n);
         System.out.println();
         System.out.println("RESULTADOS");
         met.ImprimaPila(Pila);
    }

     public static void Punto6()
    {
         Scanner sc = new Scanner(System.in);
         Validaciones v = new Validaciones();
         MetodosG met = new MetodosG();
         Puntos p = new Puntos();
         System.out.println("BIENVENIDO AL PUNTO 6");
         System.out.println("INGRESE EL TAMAÑO DE LA MATRIZ N * M");
         System.out.println("INGRESE N");
         int n = v.ValidarEntero(sc);
         System.out.println("INGRESE M");
         int m = v.ValidarEntero(sc);
         Datos[][] Matriz = new Datos[n][m];
         Matriz = met.LlenarMatriz(Matriz, n, m);

         Stack<Datos> PF = new Stack<>();
         Stack<Datos> PC = new Stack<>();
          boolean continuar = true;
     
          while (continuar) {
               System.out.println("ELIJA UNA OPCIÓN");
               System.out.println("1. LA SUMA DE TODAS LAS FILAS Y MUESTRE EL PROMEDIO DE LAS FILAS ");
               System.out.println("2. LA SUMA DE LAS COLUMNAS Y MUESTRE LA RAIZ CUADRADA DE CADA ELEMENTO");
               System.out.println("3. LA MULTIPLICACÓN DE LA MATRIZ A * B");
               System.out.println("SALIR");
               int opc = v.ValidarEntero(sc);
               switch (opc) {
                    case 1:
                         PF = met.PSumaFYC(PF, Matriz, n, m, 0);
                         PF = p.Punto6(PF, n, m, 1);
                         break;
                    case 2:
                         PC = met.PSumaFYC(PC, Matriz, n, m, 1);
                         PC = p.Punto6(PC, n, m, 2);
                         break;
                    case 3:
                         System.out.println("NO DISPONIBLE");
                         break;
                    case 4:
                         System.out.println("GRACIAS");
                         continuar = false;
                         break;
                    default:
                         System.out.println("OPCIÓN INVALIDA");
                         break;
               }
          }

    }

     public static void Punto7()
    {
     Scanner sc = new Scanner(System.in);
     Validaciones v = new Validaciones();
     MetodosG met = new MetodosG();
     Puntos p = new Puntos();   
     System.out.println("BIENVENIDO AL PUNTO 7");
     boolean continuar = true;
     Stack<Datos> Pila = new Stack<>();
     while (continuar) {
          System.out.println("ELIJA UNA OPCÓN");
          System.out.println("1. REGISTRAR NUMERO");
          System.out.println("2. CALCULAR EL CUBO DE LOS NUMERO NEGATIVOS");
          System.out.println("3. VER LA CANTIDAD DE NUMEROS COMPRENDIDOS ENTRE 20 Y 80");
          System.out.println("4. VER LA CANTIDAD DE NUMEROS POSITIVOS");
          System.out.println("5. VER LA SUMA DE LOS NUMEROS COMPRENDIDOS ENTRE 80 Y 200");
          System.out.println("6. SALIR");
          int opc = v.ValidarEntero(sc);

          switch (opc) {
               case 1:
                    Pila = met.LlenarPila(Pila,0);
                    System.out.println("ESTOS SON LOS DATOS REGISTRADOS:");
                    met.ImprimaPila(Pila);
                    break;
               case 2:
                    Pila = p.Punto7(Pila, opc);
                    break;
               case 3:
                    Pila = p.Punto7(Pila, opc);
                    break;
               case 4:
                    Pila = p.Punto7(Pila, opc);
                    break;
               case 5:
                    Pila = p.Punto7(Pila, opc);
                    break;
               case 6:
                     System.out.println("GRACIAS!!");
                     continuar = false;
                    break;
               default:
                    System.out.println("OPCIÓN INVALIDA");
                    break;
          }
     }
    }

     public static void Punto8()
    {
        Scanner sc = new Scanner(System.in);
        Validaciones v = new Validaciones();
        Puntos p = new Puntos();
        MetodosG met = new MetodosG();
         System.out.println("BIENVENIDO AL PUNTO 8");
         System.out.println("INGREESE EL TAMAÑO DE LAS DOS MATRICES N * N");
         int n = v.ValidarEntero(sc);
         Datos[][] m1 = new Datos[n][n];
         Datos[][] m2 = new Datos[n][n];
         System.out.println("INGRESE LOS DATOS DE LA PRIMERA MATRIZ");
         m1 = met.LlenarMatriz(m1, n, n);
         System.out.println("INGRESE LOS DATOS DE LA SEGUNDA MATRIZ");
         m2 = met.LlenarMatriz(m2, n, n);
         m1 = p.Modificar0(m1);
         m2 = p.Modificar0(m2);
          Queue<Datos> Cola = new LinkedList<>();
         boolean continuar = true;
         while (continuar) {
                System.out.println();
                System.out.println("ELIJA UNA OPCIÓN");
                System.out.println("1. MULTIPLICAR MATRIZ A * B");
                System.out.println("2. CALCULAR LA MEDIA DE LAS DOS MATRICES Y VER CUAL ES MAYOR");
                System.out.println("3. VER EL FACTORIAL DE LA MEDIA DE LAS DOS MATRICES");
                System.out.println("4. SALIR");
                int opc = v.ValidarEntero(sc);

                switch (opc) {
                    case 1:
                         Cola = p.Punto8_1(Cola, m1, m2, n);
                         met.ImprimaCola(Cola);
                         break;
                    case 2:
                         p.Media(m1, m2, opc, n);
                         break;
                    case 3:
                         p.Media(m1, m2, opc, n);
                         break;
                    case 4:
                         System.out.println("GRACIAS!!");
                         continuar = false;
                         break;
                    default:
                         System.out.println("OPCIÓN INVALIDA");
                         break;
                }
         }

    }

     public static void Punto9()
    {
     Scanner sc = new Scanner(System.in);
     Validaciones v = new Validaciones();
     MetodosG met = new MetodosG();
     Puntos p = new Puntos();   
     System.out.println("BIENVENIDO AL PUNTO 9");
     Stack<Datos> Pila1 = new Stack<>();
     Stack<Datos> Pila2 = new Stack<>();
     Queue<Datos> Par = new LinkedList<>();
     Queue<Datos> Impar = new LinkedList<>();
     boolean continuar = true;
     while (continuar) {
            System.out.println();
            System.out.println("ELIJA UNA OPCIÓN");
            System.out.println("1. REGISTRAR NUMERO EN LA PILA 1");
            System.out.println("2. REGISTRAR NUMERO EN LA PILA 2");
            System.out.println("3. VER LOS NUMEROS PARES");
            System.out.println("4. VER LOS NUMEROS IMPARES");
            System.out.println("5. SALIR");
            int opc = v.ValidarEntero(sc);

            switch (opc) {
               case 1:
                    Pila1 = met.LlenarPila(Pila1,0);
                    System.out.println("DATOS REGISTRADOS DE LA PILA 1");
                    met.ImprimaPila(Pila1);
                    break;
               case 2:
                    Pila2 = met.LlenarPila(Pila2,0);
                    System.out.println("DATOS REGISTRADOS DE LA PILA 2");
                    met.ImprimaPila(Pila2);
                    break;
               case 3:
                    Par = p.PyP(Pila1, Par, opc, 1);
                    Par = p.PyP(Pila2, Par, opc, 0);
                    met.ImprimaCola(Par);
                    break;
               case 4:
                    Impar = p.PyP(Pila1, Impar, opc, 1);
                    Impar = p.PyP(Pila2, Impar, opc, 0);
                    met.ImprimaCola(Impar);
                    break;
               case 5:
                    System.out.println("GRACIAS!!");
                    continuar = false;
                    break;
               default:
                    System.out.println("OPCIÓN INVALIDA");
                    break;
            }

     }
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
       Scanner sc = new Scanner(System.in); 
       Puntos p = new Puntos();
       MetodosG met = new MetodosG();
       Validaciones v = new Validaciones();
       System.out.println("BIENVENIDO AL PUNTO 12");
       System.out.println("INGRESE EL TAMAÑO DE LA MATRIZ N * N");
       int n = v.ValidarEntero(sc);
       Datos[][] matriz = new Datos[n][n];
       matriz = met.LlenarMatriz(matriz, n, n);
       Queue<Datos> Cola = new LinkedList<>();
       boolean continuar = true;
       while (continuar) {
          System.out.println();
          System.out.println("ELIJA UNA OPCIÓN");
          System.out.println("1. VER LOS DATOS DE LAS POSICIÓNES IMPARES");
          System.out.println("2. VER LOS DATOS DE LAS POSICIÓNES PARES");
          System.out.println("3. SALIR");
          int opc = v.ValidarEntero(sc);
        switch (opc) {
          case 1:
               Cola = p.Punto9(matriz, Cola, opc);
               met.ImprimaCola(Cola);
               break;
          case 2:
               Cola = p.Punto9(matriz, Cola, opc);
               met.ImprimaCola(Cola);
               break;
          case 3:
                System.out.println("GRACIAS!!");
                continuar = false;
               break;
          default:
               System.out.println("OPCIÓN INVALIDA");
               break;
        }
       }
    }

     public static void Punto13()
    {
       Scanner sc = new Scanner(System.in); 
       Puntos p = new Puntos();
       MetodosG met = new MetodosG();
       Validaciones v = new Validaciones();
     System.out.println("BIENVENIDO AL PUNTO 13 ");
     System.out.println("INGRESE EL TAMAÑODE LA MATRIZ N * M");
     System.out.println("INGRESE N ");
     int n = v.ValidarEntero(sc);
     System.out.println("INGRESE M");
     int m = v.ValidarEntero(sc);
     System.out.println("INGRESE LOS DATOS DE LA MATRIZ");
     Datos[][] Matriz = new Datos[n][m];
     Stack<Datos> Pila = new Stack<>();
     Matriz = met.LlenarMatriz(Matriz, n, m);
     boolean continuar = true;
     
     while (continuar) {
          System.out.println();
          System.out.println("ELIJA UNA OPCIÓN");
          System.out.println("1. REGISTRAR NÚMERO EN LA PILA");
          System.out.println("2. REALIZAR LA MULTIPLICACIÓN Y VER LOS PROMEDIO");
          System.out.println("3. SALIR");
          int opc = v.ValidarEntero(sc);

          switch (opc) {
               case 1:
                    Pila = met.LlenarPila(Pila, 0);
                    break;
               case 2 :
                    p.Punto13(Pila, Matriz, n, m);
                    break;
               case 3:
                    System.out.println("GRACIAS!!");
                    continuar = false;
                    break;
               default:
                    System.out.println("OPCIÓN INVALIDA");
                    break;
          }
     }
    }

     public static void Punto14()
    {
       Scanner sc = new Scanner(System.in); 
       Puntos p = new Puntos();
       MetodosG met = new MetodosG();
       Validaciones v = new Validaciones();
       System.out.println("BIENVENIDO AL PUNTO 14");
       Stack<Datos> Pila1 = new Stack<>();
       Stack<Datos> Pila2 = new Stack<>();
       Stack<Datos> Pila3 = new Stack<>();
       Queue<Datos> Cola = new LinkedList<>();
       boolean continuar = true;
       while (continuar) {
           System.out.println();
           System.out.println("ELIJA UNA OPCIÓN");
           System.out.println("1. INGRESAR NUMERO A LA PRIMERA PILA");
           System.out.println("2. INGRESAR NUMERO A LA SEGUNDA PILA");
           System.out.println("3. INGRESAR NUMERO A LA TERCERA PILA");
           System.out.println("4. ORDENAR LAS PILAS EN UNA COLA");
           System.out.println("5. VER LA PILA CON LA SUMA MAYOR");
           System.out.println("6. VER LA PILA CON LA SUMA MENOR");
           System.out.println("7. SALIR");
           int opc = v.ValidarEntero(sc);

           switch (opc) {
               case 1:
                    Pila1 = met.LlenarPila(Pila1, 0);
                    System.out.println("ESTOS SON LOS DATOS ACTUALIZADOS");
                    met.ImprimaPila(Pila1);
                    break;
               case 2:
                    Pila2 = met.LlenarPila(Pila2, 0);
                    System.out.println("ESTOS SON LOS DATOS ACTUALIZADOS");
                    met.ImprimaPila(Pila2);
                    break;
               case 3:
                    Pila3 = met.LlenarPila(Pila3, 0);
                    System.out.println("ESTOS SON LOS DATOS ACTUALIZADOS");
                    met.ImprimaPila(Pila3);
                    break;
               case 4:
                    Cola = p.Ordenar14(Cola, Pila1, 0, 1);
                    Cola = p.Ordenar14(Cola, Pila2, 0,0);
                    Cola = p.Ordenar14(Cola, Pila3, 1,0);
                    System.out.println();
                    System.out.println("RESULTADOS");
                    met.ImprimaCola(Cola);
                    break;
               case 5:
                    Cola = p.Punto14(Cola, Pila1, Pila2, Pila3, opc);
                    met.ImprimaCola(Cola);
                    break;
               case 6:
                    Cola = p.Punto14(Cola, Pila1, Pila2, Pila3, opc);
                    met.ImprimaCola(Cola);
                    break;
               case 7:
                    System.out.println("GRACIAS!!");
                    continuar = false;
                    break;
               default:
                    System.out.println("OPCIÓN INCORRECTA");
                    break;
           }
       }
    }

     public static void Punto15()
    {
         System.out.println("DISPONIBLE PRONTO!!");
    }

     public static void Punto16()
    {   
     Scanner sc = new Scanner(System.in); 
     Puntos p = new Puntos();
     MetodosG met = new MetodosG();
     Validaciones v = new Validaciones();System.out.println("BIENVENIDO AL PUNTO 16");
     Stack<Datos> Pila = new Stack<>();
     Queue<Datos> Cola = new LinkedList<>();
     boolean continuar = true;
     while (continuar) {
          System.out.println();
          System.out.println("ELIJA UNA OPCIÓN");
          System.out.println("1. INGRESAR NUEVO NUMERO A LA PILA");
          System.out.println("2. VER EL FACTORIAL DE CADA ELEMENTO");
          System.out.println("3. ORDENAR DE MAYOR A MENOR");
          System.out.println("4. VER LA SERIE DE FIBONACCI DE CADA ELEMENTO");
          System.out.println("5. VER LA RAIZ CUADRADA DE CADA ELEMENTO");
          System.out.println("6. VER EL CUBO DE LOS NUMEROS NEGATIVOS");
          System.out.println("7. SALIR");
          int opc = v.ValidarEntero(sc);

          switch (opc) {
               case 1:
                    Pila = met.LlenarPila(Pila, 0);
                    System.out.println("DATOS INGRESADOS");
                    met.ImprimaPila(Pila);
                    break;
               case 2:
                    
                    break;
               case 3:
                    
                    break;
               case 4:
                    
                    break;
               case 5:
                    
                    break;
               case 6:
                    
                    break;
               case 7:
                    System.out.println("GRACIAS");
                     continuar = false;
                    break;
               default:
                     System.out.println("OPCIÓN INVALIDA");
                    break;
          }
     }
    }
}
