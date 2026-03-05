import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int md1, md20 = 0, md50 = 0, md100 = 0, md200 = 0, md500 = 0, md1000 = 0, opc, total1,met,total2;
        do {
            System.out.println("Alcancia");
            System.out.println("1.Agregar monedas");
            System.out.println("2.Conteo de monedas");
            System.out.println("3.Valor Acumulado");
            System.out.println("4.Total Ahorrado");
            System.out.println("5.Establecer meta de Ahorro");
            System.out.println("6.Salir");
            System.out.println("Que opcion desea ingresar: ");
            opc = teclado.nextInt();
            switch (opc) {
                case 1:
                    System.out.println("Ingrese la denominacion de la moneda mostradas acontinuacion: ");
                    System.out.println("20, 50, 100, 200, 500 o 1000");

                    md1 = teclado.nextInt();
                    switch (md1) {
                        case 20:
                            md20++;
                            break;
                        case 50:
                            md50++;
                            break;
                        case 100:
                            md100++;
                            break;
                        case 200:
                            md200++;
                            break;
                        case 500:
                            md500++;
                            break;
                        case 1000:
                            md1000++;
                            break;
                        default:
                            System.out.println("ERROR denominacion incorrecta");
                    }
                    break;
                case 2:
                    System.out.println("La cantidad de monedas: ");
                    System.out.println("Moneda de 20:" + md20);
                    System.out.println("Moneda de 50" + md50);
                    System.out.println("Moneda de 100" + md100);
                    System.out.println("Moneda de 200" + md200);
                    System.out.println("Moneda de 500" + md500);
                    System.out.println("Moneda de 1000" + md1000);
                    break;
                case 3:
                    System.out.println("Valor acumulado por moneda de cada denominación:");
                    System.out.println("20: "+(md20 * 20));
                    System.out.println("50: "+(md50 * 50));
                    System.out.println("100: "+(md100 * 100));
                    System.out.println("200: "+(md200 * 200));
                    System.out.println("500: "+(md50 * 500));
                    System.out.println("1000: "+(md1000 * 1000));
                    break;
                case 4:
                    total1=(md20*20)+(md50*50)+(md100*100)+(md200*200)+(md500*500)+(md1000*10000);
                case 5:
                    System.out.println("Ingrese su meta de ahorro: ");
                    met=teclado.nextInt();
                    total2=(20*20)+(md50*50)+(md100*100)+(md200*200)+(md500*500)+(md1000*10000);
                    System.out.println("Ingrese su meta: " + met);
                    System.out.println("Ingrese lo ahorrado: " + total2);
                    if( total2 >= met){
                        System.out.println("Su meta ha sido Alcanzada!FElICIDADES¡");
                    }else{
                        System.out.println("Aun te falta!TU PUEDES¡");
                    }
                    break;
                case 6:
                    System.out.println("Esta saliendo del programa");
                    break;
            }

        } while (opc!= 6);
    }
}