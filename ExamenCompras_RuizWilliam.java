
package com.mycompany.examencompras_ruizwilliam;

import java.util.Locale;
import java.util.Scanner;

public class ExamenCompras_RuizWilliam {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US); // usa punto como separador decimal

        double valorCompra = leerValorPositivo(entrada, "Ingrese el valor de la compra: ");
        int cantidadProductos = leerEnteroPositivo(entrada, "Ingrese la cantidad de productos: ");

        double descuento = calcularDescuento(valorCompra);
        double valorFinal = calcularValorFinal(valorCompra, descuento);
        String tipoCompra = clasificarCompra(cantidadProductos);

        System.out.println("Realizaste la siguiente compra");
        System.out.println("El precio es: $" + valorCompra);
        System.out.println("Tuviste un descuento de: $" + descuento);
        System.out.println("Deberás pagar: $" + valorFinal);
        System.out.println("Tipo de compra: " + tipoCompra);

        entrada.close();
    }

    public static double leerValorPositivo(Scanner entrada, String mensaje) {
        double valor;
        do {
            System.out.print(mensaje);
            while (!entrada.hasNextDouble()) {
                System.out.println("Error: ingrese un número válido.");
                entrada.next(); // descarta lo escrito
                System.out.print(mensaje);
            }
            valor = entrada.nextDouble();
            if (valor <= 0) {
                System.out.println("Error: debe ser mayor a 0.");
            }
        } while (valor <= 0);
        return valor;
    }

    public static int leerEnteroPositivo(Scanner entrada, String mensaje) {
        int valor;
        do {
            System.out.print(mensaje);
            while (!entrada.hasNextInt()) {
                System.out.println("Error: ingrese un número entero válido.");
                entrada.next();
                System.out.print(mensaje);
            }
            valor = entrada.nextInt();
            if (valor <= 0) {
                System.out.println("Error: la cantidad debe ser mayor que cero.");
            }
        } while (valor <= 0);
        return valor;
    }

    public static double calcularDescuento(double valorCompra) {
        return (valorCompra >= 100000) ? valorCompra * 0.10 : 0;
    }

    public static double calcularValorFinal(double valorCompra, double descuento) {
        return valorCompra - descuento;
    }

    public static String clasificarCompra(int cantidadProductos) {
        if (cantidadProductos <= 5) {
            return "Compra pequeña";
        }
        if (cantidadProductos <= 10) {
            return "Compra mediana";
        }
        return "Compra mayor";
    }
}