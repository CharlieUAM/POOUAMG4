package org.example;
import java.util.List;
import java.util.Scanner;
import java.util.function.Function;
import java.util.ArrayList;

public class Empresa {
    private ArrayList<Conductores> conductores;
    private ArrayList<Viaje> viajes;
    private ArrayList<Clientes> clientes;
    private ArrayList<Vehiculo> vehiculos;

    Scanner sc = new Scanner(System.in);
    public Empresa() {
        conductores = new ArrayList<>();
        viajes = new ArrayList<>();
        clientes = new ArrayList<>();
        vehiculos = new ArrayList<>();

    }

    public void AddConductor() {
        System.out.println("Ingrese El nombre del Conductor: ");
        String name = sc.nextLine();
        System.out.println("Ingrese el numero de licencia del Conductor: ");
        String licencia = sc.nextLine();
        System.out.println("Cuantos años de experiencia tiene el conductor: ");
        Integer experiencia = sc.nextInt();
        sc.nextLine();
        Conductores conductor = new Conductores(name, licencia, experiencia);
        this.conductores.add(conductor);
    }

    public void StartViaje() {
        if (clientes.isEmpty()){
            System.out.println("No existen clientes Para los viajes");
            return;
        }
        if (vehiculos.isEmpty()){
            System.out.println("No existen vehiculos Para tus viajes");
            return;
        }
        System.out.println("Donde es el origen del viaje: ");
        String origen = sc.nextLine();
        System.out.println("Donde es el destino del viaje: ");
        String destino = sc.nextLine();
        System.out.println("Cuanto es el costo del viaje: ");
        Double costo = sc.nextDouble();
        System.out.println("Seleccione el Vehiculo: ");
        ListVehiculos();
        int selec = sc.nextInt() - 1;
        System.out.println("Seleccione el Cliente: ");
        ListClients();
        int selec2 = sc.nextInt() - 1 ;
        sc.nextLine();
        Viaje viaje = new Viaje(origen, destino,costo, vehiculos.get(selec),clientes.get(selec2));
        viajes.add(viaje);

    }


    public void AddClient(){
        System.out.println("Ingrese el nombre del Cliente: ");
        String name = sc.nextLine();
        System.out.println("Ingrese Numero telefonico del cliente: ");
        String tel = sc.nextLine();
        System.out.println("Ingrese el email del cliente: ");
        String mail = sc.nextLine();
        this.clientes.add(new Clientes(name, tel, mail));
    }

    public void AddVehiculo(){
        if  (conductores.isEmpty()){
            return;
        }
        System.out.println("Ingrese la placa del Vehiculo: ");
        String plac = sc.nextLine();
        System.out.println("Escriba el modelo del vehiculo: ");
        String model = sc.nextLine();
        System.out.println("Eliga el tipo vehiculo:\n1.Camioneta\n2.Moto\n3.Carro");
        switch (sc.nextInt()) {
            case 1:
                System.out.println("Cual es la capacidad del vehiculo: ");
                Integer capacity = sc.nextInt();
                System.out.println("Seleccione el Conductor del vehiculo: ");
                ListConductoresDis();
                int selec = sc.nextInt() - 1;
                sc.nextLine();
                conductores.get(selec).TieneVasignado = true;
                Vehiculo vehiculo = new Vehiculo(plac, model, capacity,conductores.get(selec), Vehiculo.TipoDeVehiculo.CAMIONETA);
                vehiculos.add(vehiculo);

                break;
            case 3:
                System.out.println("Cual es la capacidad del vehiculo: ");
                Integer cap = sc.nextInt();
                System.out.println("Seleccione el Conductor del vehiculo: ");
                ListConductoresDis();
                int selecc = sc.nextInt() - 1;
                sc.nextLine();
                conductores.get(selecc).TieneVasignado = true;
                Vehiculo vehiculoo = new Vehiculo(plac, model, cap,conductores.get(selecc), Vehiculo.TipoDeVehiculo.CARRO);
                vehiculos.add(vehiculoo);
                break;
            case 2:
                System.out.println("Seleccione el Conductor del vehiculo: ");
                ListConductoresDis();
                int selecci = sc.nextInt() - 1;
                sc.nextLine();
                conductores.get(selecci).TieneVasignado = true;
                Vehiculo vehiculooo = new Vehiculo(plac, model, 1,conductores.get(selecci), Vehiculo.TipoDeVehiculo.MOTO);
                vehiculos.add(vehiculooo);
                break;
        }

    }

    private void ListConductoresDis(){
        for (int i = 0; i < conductores.size(); i++) {
            if (!conductores.get(i).TieneVasignado){
                System.out.println((i+1) + ". " + conductores.get(i) + "\n");
            }
        }
    }

    public void ListVehiculos(){
        for (int i = 0; i < vehiculos.size(); i++) {
            System.out.println((i+1) + ". " + vehiculos.get(i)+ "\n");

        }
    }

    public void ListClients(){
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println((i+1) + ". " + clientes.get(i)+ "\n");

        }
    }

    public void ListConductores(){
        for (int i = 0; i < conductores.size(); i++) {
            System.out.println((i+1) + ". " + conductores.get(i)+ "\n");

        }
    }

    public void ListViajes(){
        for (int i = 0; i < viajes.size(); i++) {
            System.out.println((i+1) + ". " + viajes.get(i)+ "\n");

        }
    }
}