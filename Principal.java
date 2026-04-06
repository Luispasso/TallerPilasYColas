import java.util.Scanner;

public class Principal{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Boolean continuar = true;
        int opc;
        Menus m = new Menus();
        Validaciones v = new Validaciones();
        System.out.println("BIENVENIDO");
        while (continuar) {
            System.out.println();
            System.out.println("INGRESE EL NUMERO DEL PUNTO DEL TALLER QUE QUE QUIERE EJECUTAR DE 1 - 16");
            System.out.println("INGRESE 0 SI QUIERE FINALIZAR EL PROGRAMA");
            opc = v.ValidarEntero(sc);
            switch (opc) {
                case 1:
                    m.Punto1();
                    break;
                case 2:
                    m.Punto2();
                    break;
                case 3:
                    m.Punto3();
                    break;
                case 4:
                    m.Punto4();
                    break;
                case 5:
                    m.Punto5();
                    break;
                case 6:
                    m.Punto6();
                    break;
                case 7:
                    m.Punto7();
                    break;
                case 8:
                    m.Punto8();
                    break;
                case 9:
                    m.Punto9();
                    break;
                case 10:
                    m.Punto10();
                    break;
                case 11:
                    m.Punto11();
                    break;
                case 12:
                    m.Punto12();
                    break;
                case 13:
                    m.Punto13();
                    break;
                case 14:
                    m.Punto14();
                    break;
                case 15:
                    m.Punto15();
                    break;
                case 16:
                    m.Punto16();
                    break;
                case 0:
                    System.out.println("GRACIAS!!");
                    continuar = false;
                    break;
                default:
                    System.out.println("OPCIÓN INVALIDA");
                    System.out.println();
                    break;
            }
        }
    }
}