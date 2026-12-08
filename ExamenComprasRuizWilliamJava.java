
package com.mycompany.examencomprasruizwilliam.java;
import java.util.Scanner;


public class ExamenComprasRuizWilliamJava {

   public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double valorCompra = leerValorPositivo("Ingrese el valor de la compra: ");

        System.out.print("Ingrese la cantidad de productos: ");
        int cantidadProductos = entrada.nextInt();

      
        while (cantidadProductos <= 0) {
            System.out.println("Error: la cantidad debe ser mayor que cero.");
            System.out.print("Ingrese nuevamente la cantidad: ");
            cantidadProductos = entrada.nextInt();
        }   
    // POR alguna razón esta parte del codigo me daaa errorrrr.
      // seguí la recomendación de netbeans y me creo abajo mas codigo.
      
        double descuento = calcularDescuento(valorCompra);
        double valorFinal = calcularValorFinal(valorCompra,descuento);
        String tipoCompra = clasificarCompra(cantidadProductos);
        System.out.println("Realziaste la siguiente compra");
        System.out.println("El precio es: $" + valorCompra);
        System.out.println("Tuviste un descuento de: $" + descuento);
        System.out.println("Deberás pagar: $" + valorFinal);
        System.out.println("Tipo de compra: " + tipoCompra);

        entrada.close();
    }

   
    public static double leerValorPositivo(String mensaje) {

        Scanner entrada = new Scanner(System.in);

        double valor;

        System.out.print(mensaje);
        valor = entrada.nextDouble();

        while (valor <= 0) {
            System.out.println("NO: Debe ser mayor a 0.");
            System.out.print(mensaje);
            valor = entrada.nextDouble();
        }

        return valor;
    }
    
    public static double calcularDescuento(double valorCompra) {  

        double descuento;

        if (valorCompra >= 100000) { 
            descuento = valorCompra * 0.10;
        } else {
            descuento = 0;
        }

        return descuento;
    }
    // este es el codigo que me creo pero no tiene sentido que me de error....  PFFFFFFF  
    // CREO QUE ES LA VERSION DE JAVA; NO TIENE SENTIDO.   
    private static double calcularValorFinal(double valorCompra, double descuento) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static String clasificarCompra(int cantidadProductos) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

