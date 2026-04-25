/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import Dao.ClienteDAO;
import Dao.ServicioDAO;
import modelo.Cliente;
import modelo.Servicio;

import java.util.List;
import java.util.Scanner;

public class MenuPrincipal {

    private final Scanner sc = new Scanner(System.in);
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final ServicioDAO servicioDAO = new ServicioDAO();

    public void mostrarMenu() {
        int opcion;

        do {
            System.out.println("\n===== QUIZ 2 - CRUD MVC DAO =====");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Listar clientes");
            System.out.println("3. Actualizar cliente");
            System.out.println("4. Eliminar cliente");
            System.out.println("5. Registrar servicio");
            System.out.println("6. Listar servicios");
            System.out.println("7. Actualizar servicio");
            System.out.println("8. Eliminar servicio");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> registrarCliente();
                case 2 -> listarClientes();
                case 3 -> actualizarCliente();
                case 4 -> eliminarCliente();
                case 5 -> registrarServicio();
                case 6 -> listarServicios();
                case 7 -> actualizarServicio();
                case 8 -> eliminarServicio();
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción inválida.");
            }

        } while (opcion != 0);
    }

    private void registrarCliente() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Apellido: ");
        String apellido = sc.nextLine();

        System.out.print("Teléfono: ");
        String telefono = sc.nextLine();

        System.out.print("Correo: ");
        String correo = sc.nextLine();

        Cliente cliente = new Cliente(nombre, apellido, telefono, correo);
        clienteDAO.insertar(cliente);
    }

    private void listarClientes() {
        List<Cliente> clientes = clienteDAO.listar();

        for (Cliente c : clientes) {
            System.out.println(c.getIdCliente() + " - " + c.getNombre() + " " + c.getApellido()
                    + " - " + c.getTelefono() + " - " + c.getCorreo());
        }
    }

    private void actualizarCliente() {
        System.out.print("ID del cliente a actualizar: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Nuevo nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Nuevo apellido: ");
        String apellido = sc.nextLine();

        System.out.print("Nuevo teléfono: ");
        String telefono = sc.nextLine();

        System.out.print("Nuevo correo: ");
        String correo = sc.nextLine();

        Cliente cliente = new Cliente(id, nombre, apellido, telefono, correo);
        clienteDAO.actualizar(cliente);
    }

    private void eliminarCliente() {
        System.out.print("ID del cliente a eliminar: ");
        int id = sc.nextInt();

        clienteDAO.eliminar(id);
    }

    private void registrarServicio() {
        System.out.print("Nombre del servicio: ");
        String nombreServicio = sc.nextLine();

        System.out.print("Descripción: ");
        String descripcion = sc.nextLine();

        System.out.print("Precio: ");
        double precio = sc.nextDouble();

        System.out.print("ID del cliente: ");
        int idCliente = sc.nextInt();
        sc.nextLine();

        Servicio servicio = new Servicio(nombreServicio, descripcion, precio, idCliente);
        servicioDAO.insertar(servicio);
    }

    private void listarServicios() {
        List<Servicio> servicios = servicioDAO.listar();

        for (Servicio s : servicios) {
            System.out.println(s.getIdServicio() + " - " + s.getNombreServicio()
                    + " - " + s.getDescripcion() + " - $" + s.getPrecio()
                    + " - Cliente ID: " + s.getIdCliente());
        }
    }

    private void actualizarServicio() {
        System.out.print("ID del servicio a actualizar: ");
        int idServicio = sc.nextInt();
        sc.nextLine();

        System.out.print("Nuevo nombre del servicio: ");
        String nombreServicio = sc.nextLine();

        System.out.print("Nueva descripción: ");
        String descripcion = sc.nextLine();

        System.out.print("Nuevo precio: ");
        double precio = sc.nextDouble();

        System.out.print("Nuevo ID cliente: ");
        int idCliente = sc.nextInt();
        sc.nextLine();

        Servicio servicio = new Servicio(idServicio, nombreServicio, descripcion, precio, idCliente);
        servicioDAO.actualizar(servicio);
    }

    private void eliminarServicio() {
        System.out.print("ID del servicio a eliminar: ");
        int idServicio = sc.nextInt();

        servicioDAO.eliminar(idServicio);
    }
}