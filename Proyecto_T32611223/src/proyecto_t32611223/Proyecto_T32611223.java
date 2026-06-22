/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto_t32611223;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Diego
 */

public class Proyecto_T32611223 {

    /**
     * @param args the command line arguments
     */
    
    //Característica Nueva Implementada que no se haya visto en clases.
    static Scanner scan = new Scanner(System.in);
        
    static ArrayList<String> nombreProducto = new ArrayList<String>();
    static ArrayList<Double> precioProducto = new ArrayList<Double>();
    static ArrayList<Integer> cantidadProducto = new ArrayList<Integer>();
    
    static ArrayList<String> nombreVenta = new ArrayList<String>();
    static ArrayList<Double> precioVenta = new ArrayList<Double>();
        
    static int menu = 0;
    static int subMenu = 0;
    static double ganancias = 0.0;
        
    public static void main(String[] args) {
        // TODO code application logic here
        
        do { //while(!(menu == 3))
            
            menu = 0;//Para reiniciar el menu y usarlo dentro del MenuPrincipal
            subMenu = 0;
            
            try {
                
                MenuPrincipal();
                menu = scan.nextInt();

                MenuPrincipal();
                if (menu >= 1 && menu <= 2) {
                    
                    subMenu = scan.nextInt();//No usar scanner si el usuario ingreso una opcion fuera del rango
                    
                }//if (menu >= 1 && menu <= 2)
                
            } catch(Exception e) {
                
                scan.nextLine();
                
            }// try catch(Exception e)
            
            scan.nextLine();
            
            switch (menu){
                
                case 1:
                    
                    switch (subMenu){
                        
                        case 1:
                            
                            ListadoProducto();
                            
                        break;
                        
                        case 2:
                            
                            AgregarProducto();
                            
                        break;
                        
                        case 3:
                            
                            EliminarProducto();
                            
                        break;
                        
                        case 4:
                            
                            CantidadProducto();
                            
                        break;
                        
                        case 5:
                        break;
                        
                        default:
                            System.out.println("\u001b[31m\nLa opcion indicada no es parte del Menu.\u001b[0m");
                            
                    }//switch (subMenu)
                break;
                
                case 2:
                    switch (subMenu){
                        
                        case 1:
                            
                            ListadoVenta();
                            
                        break;
                        
                        case 2:
                            
                            TotalCompra();
                            
                        break;
                        
                        case 3:
                            
                            ReporteGanancias();
                            
                        break;
                        
                        case 4:
                        break;
                        
                        default:
                            System.out.println("\nLa opcion indicada no es parte del Menu.");
                            
                    }//switch (subMenu)
                break;
                
                case 3:
                    
                    System.out.println("\u001b[34m\n--------------------------\u001b[0m");
                    System.out.println("\u001b[34m     Fin del Programa     \u001b[0m");
                    System.out.println("\u001b[34m--------------------------\u001b[0m");
                    
                break;
                
                default:
                    System.out.println("\u001b[31m\nLa opcion indicada no es parte del Menu.\u001b[0m");
                    
            }
            
            System.out.println("");
            
        } while(!(menu == 3));
        
    }//public static void main
    
    public static void MenuPrincipal(){
        if (menu == 0){
            
            System.out.println("\u001b[34m--------------------------\u001b[0m");
            System.out.println("\u001b[34m      MENU PRINCIPAL      \u001b[0m");
            System.out.println("\u001b[34m--------------------------\u001b[0m");
            System.out.println("\u001b[34m1. Registro de Productos\u001b[0m");
            System.out.println("\u001b[34m2. Control de Ventas\u001b[0m");
            System.out.println("\u001b[34m3. Salir del Programa\u001b[0m");
            System.out.print("Elija una Opcion: ");
            
        } else {
            
            switch (menu){
                
                case 1:
                    
                    System.out.println("\u001b[34m\n--------------------------\u001b[0m");
                    System.out.println("\u001b[34m         Productos        \u001b[0m");
                    System.out.println("\u001b[34m--------------------------\u001b[0m");
                    System.out.println("\u001b[34m1. Lista de Productos\u001b[0m");
                    System.out.println("\u001b[34m2. Agregar un Producto\u001b[0m");
                    System.out.println("\u001b[34m3. Eliminar un Producto\u001b[0m");
                    System.out.println("\u001b[34m4. Agregar al Producto\u001b[0m");
                    System.out.println("\u001b[34m5. Volver al Menu Anterior\u001b[0m");
                    System.out.print("Elija una Opcion: ");
                    
                break;
                
                case 2:
                    
                    System.out.println("\u001b[34m\n--------------------------\u001b[0m");
                    System.out.println("\u001b[34m          Ventas          \u001b[0m");
                    System.out.println("\u001b[34m--------------------------\u001b[0m");
                    System.out.println("\u001b[34m1. Listado de Ventas\u001b[0m");
                    System.out.println("\u001b[34m2. Realizar una Venta\u001b[0m");
                    System.out.println("\u001b[34m3. Ganancias\u001b[0m");
                    System.out.println("\u001b[34m4. Volver al Menu Anterior\u001b[0m");
                    System.out.print("Elija una Opcion: ");
                    
                break;
            }//switch (menu)
            
        }//if (menu == 0)
    }//public static void MenuPrincipal
    
    public static void ListadoProducto() {
        System.out.println("\n-------------");
        System.out.println("   Listado   ");
        System.out.println("-------------");
        
        for (int i = 0; i < nombreProducto.size(); i++) {
            
            System.out.printf("%d. %s (%d) - $%.2f\n",i+1,nombreProducto.get(i),cantidadProducto.get(i),precioProducto.get(i));
            
        }//for (int i = 0; i < nombreProducto.size(); i++)
        
    }//public static void ListadoProducto
    
    public static void AgregarProducto() {
        String nombre = "John Doe";
        double precio = 0.0;
        int cantidad = 0;
        boolean error = true;
        
        try {
            
            System.out.print("\nNombre del Producto: ");
            nombre = scan.nextLine();

            System.out.print("Precio del Producto: $");
            precio = scan.nextDouble();

            System.out.print("Cantidad del Producto: ");
            cantidad = scan.nextInt();
            
        } catch(Exception e) {
            
            error = false;
            scan.nextLine();
            
        }
        
        if (error) {
            
            nombreProducto.add(nombre);
            precioProducto.add(precio);
            cantidadProducto.add(cantidad);
            
        } else {
            
            System.out.println("\u001b[31mError al Agregar Producto\u001b[0m");
            
        }//if (error)
        
    }//public static void AgregarProducto()
    
    public static void EliminarProducto() {
        int eliminar = 0;
        
        for (int i = 0; i < nombreProducto.size(); i++) {
            
            System.out.printf("\n%d. %s",i+1,nombreProducto.get(i));
            
        }//for (int i = 0; i < nombreProducto.size(); i++)
        
        try {
        
            System.out.print("\nCual desea Eliminar: ");
            eliminar = scan.nextInt();
            eliminar--;
            
        } catch(Exception e) {
            
            System.out.println("\u001b[31mError al Eliminar Producto\u001b[0m");
            scan.nextLine();
            
        }//try catch(Exception e)
        
        if (!(nombreProducto.isEmpty()) && eliminar < nombreProducto.size() && eliminar >= 0) {
            
            nombreProducto.remove(eliminar);
            precioProducto.remove(eliminar);
            cantidadProducto.remove(eliminar);
            
        } else {
            
            System.out.println("\u001b[31mNo existe ese Producto\u001b[0m");
            
        }//if (!(eliminar == 0) && eliminar <= nombreProducto.size())
        
    }//public static void EliminarProducto()
    
    public static void CantidadProducto() {
        int producto = 0;
        int agregar = 0;
        
        for (int i = 0; i < nombreProducto.size(); i++) {
            
            System.out.printf("\n%d. %s (%d)",i+1,nombreProducto.get(i),cantidadProducto.get(i));
            
        }//for (int i = 0; i < nombreProducto.size(); i++)
        
        try {
            
            System.out.print("\nProducto para Aumentar Cantidad: ");
            producto = scan.nextInt();
            producto--;
            
            if (!(nombreProducto.isEmpty()) && producto < nombreProducto.size() && producto >= 0) {
                
                System.out.print("Cantidad de Producto para Agregar: ");
                agregar = scan.nextInt();
                
                if (agregar > 0) {
                    
                    cantidadProducto.set(producto, cantidadProducto.get(producto) + agregar);
                    
                } else {
                    
                    System.out.println("\u001b[31mNumero debe ser Mayor a 0\u001b[0m");
                    
                }//if (agregar > 0)
                
            } else { 
                
                System.out.println("\u001b[31mNo existe ese Producto\u001b[0m");
                
            }
            
        } catch(Exception e) {
            
            System.out.println("\u001b[31mError al agregar Cantidad al Producto\u001b[0m");
            scan.nextLine();
            
        }//try catch(Exception e)
        
    }//public static void CantidadProducto()
    
    public static void ListadoVenta() {
        System.out.println("--------------");
        System.out.println("   Registro   ");
        System.out.println("--------------");
        
        for (int i = 0; i < nombreVenta.size(); i++) {
            
            System.out.printf("%d. %s - $%.2f\n",i+1,nombreVenta.get(i),precioVenta.get(i));
            
        }//for (int i = 0; i < nombreProducto.size(); i++)
        
    }//public static void RegistroVenta()
    
    public static void TotalCompra() {
        int compra = 0;
        boolean error = true;
        
        for (int i = 0; i < nombreProducto.size(); i++) {
            
            System.out.printf("\n%d. %s (%d) - $%.2f",i+1,nombreProducto.get(i),cantidadProducto.get(i),precioProducto.get(i));
            
        }//for (int i = 0; i < nombreProducto.size(); i++)
        
        try {
            
            System.out.print("\nProducto a Vender: ");
            compra = scan.nextInt();
            compra--;
        
        } catch (Exception e) {
            
            error = false;
            scan.nextLine();
            
        }//try catch (Exception e)
        
        if (!(nombreProducto.isEmpty()) && compra < nombreProducto.size() && error) {
            
            if (cantidadProducto.get(compra) > 0) {
                
                cantidadProducto.set(compra, cantidadProducto.get(compra) - 1);
                ganancias += precioProducto.get(compra);
                
                nombreVenta.add(nombreProducto.get(compra));
                precioVenta.add(precioProducto.get(compra));
                
            } else {
                System.out.println("\u001b[31mProducto Agotado\u001b[0m");
            }//if (cantidadProducto.get(compra) > 0)
            
        } else {
            
            System.out.println("\u001b[31mError de Venta\u001b[0m");
            
        }//if (!(nombreProducto.isEmpty()) && vender <= nombreProducto.size() && error)
        
    }//public static void TotalCompra()
    
    public static void ReporteGanancias() {
        
        System.out.printf("\nGanancias: $%.2f\n",ganancias);
        
    }
    
}//public class
