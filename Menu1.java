/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package menu1;
import java.util.Scanner;

public class Menu1 {

    public static void main(String[] args) {
      Scanner leer = new Scanner(System.in);
        System.out.println(" 1. Area ");
        System.out.println(" 2. Boleteria ");
        System.out.println(" 3. Tablas de multiplicar ");
        System.out.println(" 4. Calculo de Factorial");
        System.out.println(" 5. Calculo de potencia");
        System.out.println(" 6. Numero primo");
        System.out.println(" 7. Salir");
        System.out.println(" Ingrese la opcion ");
        int opcion = leer.nextInt();

        while (opcion != 7) {
            if (opcion == 1) {
                System.out.println(" Ingrese la altura ");
                float altura = leer.nextFloat();
                System.out.println(" Ingrese la base ");
                float base = leer.nextFloat();
                float area = (altura * base) / 2;
                System.out.printf(" area % .2f \n", area);
            } else if (opcion == 2){
                System.out.println(" Ingrese código:(1 o 2 ");
                int codigo = leer.nextInt();
                System.out.println(" Ingrese la cantidad ");
                int cantidad = leer.nextInt();
                float pago;
                if (codigo == 1){
                    pago = cantidad * 200;
                } else if (codigo == 2) {
                    pago = cantidad * 110;
                } else {
                    pago = 0;
                    System.out.println(" Codigo incorrecto ");
                }
                  if (pago > 0) {
                    System.out.println(" El pago es:" + pago);
                }
            }else if (opcion == 3){
                System.out.printf("Ingrese el limite de la tabla: %n");
                int lim = leer.nextInt();
                System.out.printf("Ingrese un numero: %n");
                int num = leer.nextInt();
                int contador = 1;
                while (contador <= lim){
                    System.out.printf("%d x %d = %d%n",num,contador,(num*contador));
                    contador = contador + 1;
                }
            } else if (opcion == 4){
                System.out.println("Ingrese un numero:");
                int num = leer.nextInt();
                int contador = 0;
                int acum = 1;
                while (contador <= num){
                    contador = contador + 1; 
                    acum = acum * contador;
                }
                System.out.printf("El factorial de %d es: %d%n",num,acum);
            } else if (opcion == 5){
                System.out.println("Ingrese un numero");
                int num = leer.nextInt();
                System.out.println("Ingrese el numero para la potencia");
                int potencia = leer.nextInt();
                int contador = 1;
                int acum = 1;
                while (contador <= potencia){
                    acum = acum * num;
                    contador = contador + 1;
                }
                System.out.printf("La potencia es: %d%n",acum);
            } else{
                System.out.println("Ingrese un numero:");
                int num = leer.nextInt();
                if (num <= 3 && num >= 1){
                    System.out.println("Es un numero primo");
                } else if (num%2==0 || num%3==0){
                    System.out.println("No es un numero primo");
                } else{
                    System.out.println("Es un numero primo");
                }
            }
            System.out.println(" 1. Area ");
            System.out.println(" 2. Boleteria ");
            System.out.println(" 3. Tablas de Multiplicar ");
            System.out.println(" 4. Calculo de Factorial");
            System.out.println(" 5. Calculo de potencia");
            System.out.println(" 6. Numero primo");
            System.out.println(" 7. Salir");
            System.out.println(" Ingrese la opcion ");
            opcion = leer.nextInt();
        }
    }       
}
