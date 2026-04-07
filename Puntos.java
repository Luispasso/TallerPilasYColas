import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Puntos{


    // PUNTO 2

    public void invertir(String Cadena)
    {
       Stack<Datos> Pila = new Stack<>();
        for (int i = Cadena.length() - 1; i >= 0; i--) {
            Datos o = new Datos();
            o.setCaracter(Cadena.charAt(i));
            Pila.push(o);
       }
       System.out.println();
       System.out.println("LA CADENA DE CARACTER ES:");
       System.out.println(Cadena);
       System.out.println();
       System.out.println("LA CADENA INVERTIDA ES:");
       for (Datos o : Pila) {
        System.out.print(o.getCaracter());
       }
       System.out.println();
       System.out.println();
       System.out.println("LA CADENA TIENE " + Cadena.length() + " Caracteres");
    }

    // PUNTO 3

    public Stack<Datos> Modificar(Stack<Datos> Pila , int n)
    {
        Stack<Datos> Aux = new Stack<>();
        
       for (Datos o : Pila) {
            
        if(n == 2)
        {
            if(o.getNumero() < 0)
            {
                o.setNumero(0);
            }
        }
        else if(n == 3)
        {
            if(o.getNumero() >= 8 && o.getNumero() <= 20)
            {
                o.setNumero(50);
            }
        }
        else
        {
            if(o.getNumero() > 60 && o.getNumero() < 62)
            {
                o.setNumero(100);
            }
        }
       } 
        return Pila;
    }
    // PUNTO 4
    
     public Stack<Datos> Punto4(Stack<Datos> Pila)
     {
        Scanner sc = new Scanner(System.in);
        MetodosG met = new MetodosG();
        if(Pila.isEmpty())
        {
           System.out.println("PILA VACIA, POR FAVOR LLENE LA PILA");
           Pila = met.LlenarPila(Pila, 1);
        }
        else{
            boolean continuar = true;
            while (continuar) {
            System.out.println("POR FAVOR INGRESE EL DATO QUE DESEA BUSCAR");
            char buscar = sc.next().charAt(0);
            int con = 0, sw = 1;
             for (Datos o : Pila) {
                con++;
                if(o.getCaracter() == buscar)
                {
                    System.out.println("DATO ENCONTRADO EN LA POSICÓN " + con);
                    continuar = false;
                    sw = 0;
                }
             }
            
             if(sw == 1)
             {
                System.out.println("DATO NO ENCONTRADO");
             }
            }
        }
        return Pila;
     }
    
    // PUNTO 5

    public Stack<Datos> Factorial5(Stack<Datos> Pila, Datos[][] Vector, int n)
    {
        MetodosG met = new MetodosG();
        for (int i = 0; i < n; i++) {         
            Datos o = new Datos();
            o.setNumero(met.factorial(Vector[0][i].getNumero()));
            Pila.push(o);
        }
        return Pila;
    }

    // PUNTO 6

    public Stack<Datos> Punto6(Stack<Datos> Pila, int n, int m, int s)
    {
        MetodosG met = new MetodosG();
            for (Datos o : Pila) {
            if(s == 1)
            {
            o.setNum(met.Promedio(o.getNumero(), m));
            }
            else
            {
            o.setNum(met.Raiz(o.getNumero(), 1.0, 2));
            }
        }
   
        

         if(s == 1)
            {
              System.out.println("SUMA   PROMEDIO");
            }
            else
            {
                System.out.println("SUMA   RAIZ_CUADRADA");
            }
        for (Datos o : Pila) {
        System.out.printf(o.getNumero() + "      " + "%.1f", o.getNum());
        System.out.println();
        }

        return Pila;   
    }
    
    // PUNTO 7

    public Stack<Datos> Punto7(Stack<Datos> Pila, int opc)
    {
        MetodosG met = new MetodosG();
       int con = 0;
        for (Datos o : Pila) {
               if(opc == 2)
               {
                  if(o.getNumero() < 0)
                  {
                  o.setNum(met.Raiz((o.getNumero() * -1), 9.0,3));
                  }
               }
               else if(opc == 3)
               {
                    if(o.getNumero() > 20 && o.getNumero() < 80)
                    {
                        con++;
                    }
               }
               else if(opc == 4)
               {
                 if(o.getNumero() > 0)
                 {
                    con++;
                 }
               }
               else
               {
                if(o.getNumero() > 80 && o.getNumero() < 200)
                {
                    con = con + o.getNumero();
                }
               }        
        }
        
        System.out.println();
        System.out.println("RESULTADOS");
        if(opc == 2)
        {
         System.out.println("NUMERO    CUBO");
            for (Datos o : Pila) {
                
                if(o.getNum() != 0)
                {
                 System.out.printf(o.getNumero() + "      " + "%.1f", (o.getNum() * -1));
                 System.out.println();
                }
            }
        }
        else
        {
         System.out.println(con);
        }
        System.out.println();

        return Pila;    
    }

    // PUNTO 8

    public Datos[][] Modificar0(Datos[][] m)
    {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                if(m[i][j].getNumero() < 0)
                {
                    m[i][j].setNumero(0);
                }
            }
        }
        return m;
    }

   public Queue<Datos> Punto8_1(Queue<Datos> Cola, Datos[][] m1, Datos[][] m2, int n)  
   {
    MetodosG met = new MetodosG();
    Datos[] Vector = new Datos[n * n];
    int l = Cola.size();
    for (int i = 0; i < l; i++) {
        Cola.remove();
    }

    Vector = met.MultiplicarM(m1, m2, Vector, n, n, n);
    for (int i = 0; i < Vector.length; i++) {
        Cola.add(Vector[i]);
    }
    return Cola;
   }

   public void Media(Datos[][] m1, Datos[][] m2, int opc, int n)
   {
       int con1 = 0, con2 = 0;
       MetodosG  met = new MetodosG();
       for (int i = 0; i < m1.length; i++) {
        for (int j = 0; j < m1.length; j++) {
            con1 = con1 + m1[i][j].getNumero();
        }
       }

       for (int i = 0; i < m1.length; i++) {
        for (int j = 0; j < m1.length; j++) {
            con2 = con2 + m2[i][j].getNumero();
        }
       }
       
       double media1, media2;
       media1 = met.Promedio(con1, n * n);
       media2 = met.Promedio(con2, n * n);

       if(opc == 2)
       {
          System.out.printf("LA MEDIA DE LA MATRIZ A ES: " + "%.1f", media1);
          System.out.println();
          System.out.printf("LA MEDIA DE LA MATRIZ B ES: " + "%.1f", media2);
          System.out.println();
          char con = 'A';
          if(media1 < media2)
          {
            con = 'B';
          }
          System.out.println("LA MATRIZ QUE TIENE LA MEDIA MAYOR ES LA MATRIZ " + con);
       }
       else{
        int fac1, fac2;
        fac1 = (int)media1;
        fac2 = (int)media2;

        fac1 = met.factorial(fac1);
        fac2 = met.factorial(fac2);
        
        System.out.println("EL FACTORIAL DE LA MEDIA DE LA MATRIZ A ES: "  + fac1);
        System.out.println("EL FACTORIAL DE LA MEDIA DE LA MATRIZ B ES: "  + fac2); 
       }
   }

   // PUNTO 9

       public Queue<Datos> PyP(Stack<Datos> Pila, Queue<Datos> Cola, int opc, int n)
   {
        if(n == 1)
        {
        int l = Cola.size();
        for (int i = 0; i < l; i++) {
             Cola.remove();
        }

        }
   
          for (Datos o : Pila) {
             if(opc == 3)
             {
                if((o.getNumero() % 2) == 0)
               {
                 Datos P = new Datos();
                 P.setNumero(o.getNumero());
                 Cola.add(P);
               }
             }
            else
             {
                if((o.getNumero() % 2) != 0)
                {
                Datos P = new Datos();
                P.setNumero(o.getNumero());
                Cola.add(P);
                }
             }
              
          }
      
      
      return Cola;
   }

   // PUNTO 12
   public Queue<Datos> Punto9(Datos[][] Matriz, Queue<Datos> Cola, int opc)
   {
    int l = Cola.size();
    for (int i = 0; i < l; i++) {
        Cola.remove();
    }
    
    for (int i = 0; i < Matriz.length; i++) {
        for (int j = 0; j < Matriz.length; j++) {
            if(opc == 1)
            {
               if(((i + j) % 2) != 0)
               {
                Cola.add(Matriz[i][j]);
               }
            }
            else
            {
                if(((i + j) % 2) == 0)
               {
                Cola.add(Matriz[i][j]);
               }
            }
        }
    }
    return Cola;
   }

   // PUNTO 13

   public void Punto13(Stack<Datos> Pila, Datos[][] Matriz, int n, int m){
    MetodosG met = new MetodosG();
    Queue<Datos> Cola = new LinkedList<>();
    double Promedio;
    
    int l = Cola.size();
    for (int i = 0; i < l; i++) {
        Cola.remove();
    }

    int Suma = 0, s = Pila.size();
    for (Datos o : Pila) {
        Suma = o.getNumero() + Suma;
    }
    Promedio = met.Promedio(Suma, s);
    System.out.println("EL PROMEDIO ANTES DE LA MULTIPLICACIÓN ES DE: " + Promedio);
     
   for (Datos o : Pila) {
    int multiplicacion = 0;
     for (int i = 0; i < n; i++) {
        for (int j = 0; j < m; j++) {
         multiplicacion = multiplicacion + (o.getNumero() * Matriz[i][j].getNumero());
        }
    }
    
    if(multiplicacion > 1000)
    {
        multiplicacion = 1000;
    }
    else if(multiplicacion > 490 && multiplicacion < 500)
    {
        multiplicacion = 500;
    }

    Datos p = new Datos();
    p.setNumero(multiplicacion);
    Cola.add(p);
    }
    
    System.out.println("ESTE ES EL RESULTADO DE LA MUMLTIPLICACIÓN");
    met.ImprimaCola(Cola);
    int Suma2 = 0;
    for (Datos o : Cola) {
        Suma2 = Suma2 + o.getNumero();
    }
    Promedio = met.Promedio(Suma2, s);
    System.out.println("EL PROMEDIO DESPUES DE LA MULTIPLICACIÓN ES DE: " + Promedio);

   }

   // PUNTO 14

   public Queue<Datos> Ordenar14(Queue<Datos> Cola, Stack<Datos> Pila, int sw, int sw1)
   {
     MetodosG met = new MetodosG();
    if(sw1 == 1)
      {
        int l = Cola.size();
        for (int i = 0; i < l; i++) {
        Cola.remove();
        }
      }
     
      
      for (Datos o : Pila) {
        int s = 0;
        for (Datos p : Cola) {
            if(o.getNumero() == p.getNumero())
            {
                s = 1;
            }
        }
        if(s == 0){
            Datos k = new Datos();
            k.setNumero(o.getNumero());
            Cola.add(k);
        }
      }

      // ORDENAR
      if(sw == 1)
      {
        Cola = met.Ordenar(Cola);
      }

     return Cola;
   }

   public Queue<Datos> Punto14(Queue<Datos> Cola, Stack<Datos> Pila1, Stack<Datos> Pila2, Stack<Datos> Pila3,int opc)
   {
    int l = Cola.size();
        for (int i = 0; i < l; i++) {
        Cola.remove();
        }
    int con1 = 0, con2 = 0, con3 = 0;
     
    for (Datos o : Pila1) {
        con1 += o.getNumero();
    }

    for (Datos o : Pila2) {
        con2 += o.getNumero();
    }

    for (Datos o : Pila3) {
        con3 += o.getNumero();
    }

    if(opc == 5)
    {
      if(con1 > con2 && con1 > con3)
      {
        for (Datos o : Pila1) {
            Cola.add(o);
        }
        System.out.println();
        System.out.println("LA PILA QUE TIENE LA SUMA MAYOR ES LA PILA 1");
      }
      else if(con2 > con1 && con2 > con3)
      {
           for (Datos o : Pila2) {
            Cola.add(o);
        }    
        System.out.println();
        System.out.println("LA PILA QUE TIENE LA SUMA MAYOR ES LA PILA 2");
      }
      else
      {
           for (Datos o : Pila3) {
            Cola.add(o);
        }
        System.out.println();
        System.out.println("LA PILA QUE TIENE LA SUMA MAYOR ES LA PILA 3");
      }
    }
    else
    {
       if(con1 < con2 && con1 < con3)
      {
        for (Datos o : Pila1) {
            Cola.add(o);
        }
        System.out.println();
        System.out.println("LA PILA QUE TIENE LA SUMA MENOR ES LA PILA 1");
      }
      else if(con2 < con1 && con2 < con3)
      {
           for (Datos o : Pila2) {
            Cola.add(o);
        }    
        System.out.println();
        System.out.println("LA PILA QUE TIENE LA SUMA MENOR ES LA PILA 2");
      }
      else
      {
           for (Datos o : Pila3) {
            Cola.add(o);
        }
        System.out.println();
        System.out.println("LA PILA QUE TIENE LA SUMA MENOR ES LA PILA 3");
      }
    }
    return Cola;
   }

   // PUNTO 16
   
    public Queue<Datos> Ordenar14(Queue<Datos> Cola, Stack<Datos> Pila, int opc)
    {
        MetodosG met = new MetodosG();
        if(opc == 2)
        {
            for (Datos o : Pila) {
                Datos p = new Datos();
                p.setNumero(met.factorial(o.getNumero()));
                Cola.add(p);
            }
        }
        return Cola;
    }

}
