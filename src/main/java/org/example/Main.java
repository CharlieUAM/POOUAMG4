package org.example;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Empresa emp = new Empresa();
        Clientes Cliente;
        while(true){
            System.out.println("-----SISTEMA DE TRASNPORTE PRIVADO-------");
            System.out.println("1. Agregar conductor");
            System.out.println("2. Agregar Cliente");
            System.out.println("3. Iniciar viaje");
            System.out.println("4. Agregar vehiculo");
            System.out.println("5. Salir");
            System.out.println("6. OPCIONES DE EMPRESA");
            int opcion = sc.nextInt();
            sc.nextLine();
            if (opcion == 6) {
                while(true){
                    System.out.println("-----OPCIONES DE EMPRESA-----");
                    System.out.println("1. Lista de Clientes");
                    System.out.println("2. Lista de Conductores");
                    System.out.println("3. Lista de Vehiculos");
                    System.out.println("4. Viajes hechos");
                    System.out.println("5. Atras");
                    int opcion2 = sc.nextInt();
                    if(opcion2 == 5){
                        break;
                    }
                    switch (opcion2) {
                        case 1:
                            emp.ListClients();
                            System.out.println("\nPresiona enter para ir hacia atras.");
                            sc.nextLine();
                            sc.nextLine();
                            break;
                        case 2:
                            emp.ListConductores();
                            System.out.println("\nPresiona enter para ir hacia atras.");
                            sc.nextLine();
                            sc.nextLine();
                            break;
                        case 3:
                            emp.ListVehiculos();
                            System.out.println("\nPresiona enter para ir hacia atras.");
                            sc.nextLine();
                            sc.nextLine();
                            break;
                        case 4:
                            emp.ListViajes();
                            System.out.println("\nPresiona enter para ir hacia atras.");
                            sc.nextLine();
                            sc.nextLine();
                            break;

                    }
                }
            }
            switch(opcion){
                case 1:
                    emp.AddConductor();
                    break;
                case 2:
                    emp.AddClient();
                    break;
                case 3:
                    emp.StartViaje();
                    break;
                case 4:
                    emp.AddVehiculo();
                    break;
                case 5:
                    System.exit(0);
            }

        }
    }
}