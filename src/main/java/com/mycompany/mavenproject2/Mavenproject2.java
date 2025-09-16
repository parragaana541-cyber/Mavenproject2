/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject2;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Mavenproject2 {

    public static void main(String[] args) {
     
        List<Double> carrito = new ArrayList<>();
        try (Scanner sc = new Scanner(System.in)) {
            boolean ejecutando = true;
            
            while (ejecutando) {
                mostrarMenu();
                int opcion = leerOpcion(sc);
                
                switch (opcion) {
                    case 1 -> agregarProducto(carrito, sc);
                    case 2 -> pagar(carrito, sc);
                    case 3 -> {
                        ejecutando = false;
                        System.out.println("¡Gracias por preferirnos!");
                    }
                    default -> System.out.println("Opción no válida. Intente nuevamente.");
                }
            }
        }
    }
    
    static void mostrarMenu() {
        System.out.println("1. Registrar/n2. Consultar/n3. Salir");
        System.out.println("1. Agregar producto");
        System.out.println("2. Pagar");
        System.out.println("3. Salir");
        System.out.print("Seleccione una opción: ");
    }
    
    static int leerOpcion(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Por favor, ingrese un número válido.");
            sc.next();
            System.out.print("opción 1: ");
        }
        return sc.nextInt();
    }
    
    static void agregarProducto(List<Double> carrito, Scanner sc) {
        System.out.print("Ingrese el precio del producto: ");
        
        while (!sc.hasNextDouble()) {
            System.out.println("Por favor, ingrese un precio válido.");
            sc.next(); 
            System.out.print("Ingrese el precio del producto: ");
        }
        var precios=List.of(12.3,50.10,99.1);
        double precio = sc.nextDouble();
        
        if (precio >0) {
            carrito.add(precio);
            System.out.printf("Producto agregado: $%.2f%n", precio);
        } else {
            System.out.println("El precio debe ser mayor a cero.");
        }
    }
    
    static double calcularSubtotal(List<Double> carrito) {
        double subtotal = 0;
        for (double precio : carrito) {
            subtotal += precio;
        }
        return subtotal;
    }

    private static double calcularImpuesto(double subtotal){
   
        return subtotal * 0.15;
    }
    static double total(double subtotal, double impuesto) {
        return subtotal + impuesto;
    }
    
    static void confirmarCompra(String correo, double total) {
        System.out.printf("Se ha enviado un correo de confirmación a %s%n", correo);
        System.out.printf("Total de la compra: $%.2f%n", total);
    }
    
    static void pagar(List<Double> carrito, Scanner sc) {
        if (carrito.isEmpty()) {
            System.out.println("El carrito está vacío. Agregue productos antes de pagar.");
            return;
        }
        
        double subtotal = calcularSubtotal(carrito);
        double impuesto = calcularImpuesto(subtotal);
        double total = total(subtotal, impuesto);
        
        System.out.println(" RESUMEN DE COMPRA");
        System.out.printf("Subtotal: $%.2f%n", subtotal);
        System.out.printf("Impuesto (15%%): $%.2f%n", impuesto);
        System.out.printf("Total: $%.2f%n", total);
        
        System.out.print("ingrese su correo electrónico para confirmar la compra: ");
        sc.nextLine();
        String correo = sc.nextLine();
      
        confirmarCompra(correo, total);
        carrito.clear();
        System.out.println("¡Compra realizada con éxito!");
    }
}
    
        
  
