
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
        System.out.println("Realizaste la siguiente compra");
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
    private static double calcularValorFinal(double valorCompra, double descuento) {
        return valorCompra - descuento;
    }

    private static String clasificarCompra(int cantidadProductos) {
        if (cantidadProductos <= 5) {
            return "Compra pequeña";
        }
        if (cantidadProductos <= 10) {
            return "Compra mediana";
        }
        return "Compra mayor";
    }
}

