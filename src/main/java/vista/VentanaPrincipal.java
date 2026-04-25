/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import Dao.ClienteDAO;
import Dao.ServicioDAO;
import modelo.Cliente;
import modelo.Servicio;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VentanaPrincipal extends JFrame {

    private ClienteDAO clienteDAO = new ClienteDAO();
    private ServicioDAO servicioDAO = new ServicioDAO();

    private JTextField txtIdCliente, txtNombre, txtApellido, txtTelefono, txtCorreo;
    private JTextField txtIdServicio, txtNombreServicio, txtDescripcion, txtPrecio, txtIdClienteServicio;

    private JTable tablaClientes, tablaServicios;
    private DefaultTableModel modeloClientes, modeloServicios;

    public VentanaPrincipal() {
        setTitle("Quiz 2 - CRUD Clientes y Servicios");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane pestañas = new JTabbedPane();

        pestañas.addTab("Clientes", panelClientes());
        pestañas.addTab("Servicios", panelServicios());

        add(pestañas);
    }

    private JPanel panelClientes() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel formulario = new JPanel(new GridLayout(5, 2, 10, 10));
        formulario.setBorder(BorderFactory.createTitledBorder("Datos del Cliente"));

        txtIdCliente = new JTextField();
        txtNombre = new JTextField();
        txtApellido = new JTextField();
        txtTelefono = new JTextField();
        txtCorreo = new JTextField();

        formulario.add(new JLabel("ID Cliente:"));
        formulario.add(txtIdCliente);

        formulario.add(new JLabel("Nombre:"));
        formulario.add(txtNombre);

        formulario.add(new JLabel("Apellido:"));
        formulario.add(txtApellido);

        formulario.add(new JLabel("Teléfono:"));
        formulario.add(txtTelefono);

        formulario.add(new JLabel("Correo:"));
        formulario.add(txtCorreo);

        JPanel botones = new JPanel();

        JButton btnAgregar = new JButton("Agregar");
        JButton btnListar = new JButton("Listar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");

        botones.add(btnAgregar);
        botones.add(btnListar);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnLimpiar);

        modeloClientes = new DefaultTableModel();
        modeloClientes.addColumn("ID");
        modeloClientes.addColumn("Nombre");
        modeloClientes.addColumn("Apellido");
        modeloClientes.addColumn("Teléfono");
        modeloClientes.addColumn("Correo");

        tablaClientes = new JTable(modeloClientes);
        JScrollPane scroll = new JScrollPane(tablaClientes);

        JPanel arriba = new JPanel(new BorderLayout());
        arriba.add(formulario, BorderLayout.CENTER);
        arriba.add(botones, BorderLayout.SOUTH);

        panel.add(arriba, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        btnAgregar.addActionListener(e -> agregarCliente());
        btnListar.addActionListener(e -> listarClientes());
        btnActualizar.addActionListener(e -> actualizarCliente());
        btnEliminar.addActionListener(e -> eliminarCliente());
        btnLimpiar.addActionListener(e -> limpiarCliente());

        tablaClientes.getSelectionModel().addListSelectionListener(e -> {
            int fila = tablaClientes.getSelectedRow();

            if (fila >= 0) {
                txtIdCliente.setText(tablaClientes.getValueAt(fila, 0).toString());
                txtNombre.setText(tablaClientes.getValueAt(fila, 1).toString());
                txtApellido.setText(tablaClientes.getValueAt(fila, 2).toString());
                txtTelefono.setText(tablaClientes.getValueAt(fila, 3).toString());
                txtCorreo.setText(tablaClientes.getValueAt(fila, 4).toString());
            }
        });

        return panel;
    }

    private JPanel panelServicios() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel formulario = new JPanel(new GridLayout(5, 2, 10, 10));
        formulario.setBorder(BorderFactory.createTitledBorder("Datos del Servicio"));

        txtIdServicio = new JTextField();
        txtNombreServicio = new JTextField();
        txtDescripcion = new JTextField();
        txtPrecio = new JTextField();
        txtIdClienteServicio = new JTextField();

        formulario.add(new JLabel("ID Servicio:"));
        formulario.add(txtIdServicio);

        formulario.add(new JLabel("Nombre Servicio:"));
        formulario.add(txtNombreServicio);

        formulario.add(new JLabel("Descripción:"));
        formulario.add(txtDescripcion);

        formulario.add(new JLabel("Precio:"));
        formulario.add(txtPrecio);

        formulario.add(new JLabel("ID Cliente:"));
        formulario.add(txtIdClienteServicio);

        JPanel botones = new JPanel();

        JButton btnAgregar = new JButton("Agregar");
        JButton btnListar = new JButton("Listar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");

        botones.add(btnAgregar);
        botones.add(btnListar);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnLimpiar);

        modeloServicios = new DefaultTableModel();
        modeloServicios.addColumn("ID Servicio");
        modeloServicios.addColumn("Nombre Servicio");
        modeloServicios.addColumn("Descripción");
        modeloServicios.addColumn("Precio");
        modeloServicios.addColumn("ID Cliente");

        tablaServicios = new JTable(modeloServicios);
        JScrollPane scroll = new JScrollPane(tablaServicios);

        JPanel arriba = new JPanel(new BorderLayout());
        arriba.add(formulario, BorderLayout.CENTER);
        arriba.add(botones, BorderLayout.SOUTH);

        panel.add(arriba, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        btnAgregar.addActionListener(e -> agregarServicio());
        btnListar.addActionListener(e -> listarServicios());
        btnActualizar.addActionListener(e -> actualizarServicio());
        btnEliminar.addActionListener(e -> eliminarServicio());
        btnLimpiar.addActionListener(e -> limpiarServicio());

        tablaServicios.getSelectionModel().addListSelectionListener(e -> {
            int fila = tablaServicios.getSelectedRow();

            if (fila >= 0) {
                txtIdServicio.setText(tablaServicios.getValueAt(fila, 0).toString());
                txtNombreServicio.setText(tablaServicios.getValueAt(fila, 1).toString());
                txtDescripcion.setText(tablaServicios.getValueAt(fila, 2).toString());
                txtPrecio.setText(tablaServicios.getValueAt(fila, 3).toString());
                txtIdClienteServicio.setText(tablaServicios.getValueAt(fila, 4).toString());
            }
        });

        return panel;
    }

    private void agregarCliente() {
        try {
            int id = Integer.parseInt(txtIdCliente.getText());
            String nombre = txtNombre.getText();
            String apellido = txtApellido.getText();
            String telefono = txtTelefono.getText();
            String correo = txtCorreo.getText();

            Cliente cliente = new Cliente(id, nombre, apellido, telefono, correo);
            clienteDAO.insertar(cliente);

            JOptionPane.showMessageDialog(this, "Cliente agregado correctamente");
            listarClientes();
            limpiarCliente();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al agregar cliente: " + e.getMessage());
        }
    }

    private void listarClientes() {
        modeloClientes.setRowCount(0);

        List<Cliente> lista = clienteDAO.listar();

        for (Cliente c : lista) {
            modeloClientes.addRow(new Object[]{
                    c.getIdCliente(),
                    c.getNombre(),
                    c.getApellido(),
                    c.getTelefono(),
                    c.getCorreo()
            });
        }
    }

    private void actualizarCliente() {
        try {
            int id = Integer.parseInt(txtIdCliente.getText());
            String nombre = txtNombre.getText();
            String apellido = txtApellido.getText();
            String telefono = txtTelefono.getText();
            String correo = txtCorreo.getText();

            Cliente cliente = new Cliente(id, nombre, apellido, telefono, correo);
            clienteDAO.actualizar(cliente);

            JOptionPane.showMessageDialog(this, "Cliente actualizado correctamente");
            listarClientes();
            limpiarCliente();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar cliente: " + e.getMessage());
        }
    }

    private void eliminarCliente() {
        try {
            int id = Integer.parseInt(txtIdCliente.getText());

            clienteDAO.eliminar(id);

            JOptionPane.showMessageDialog(this, "Cliente eliminado correctamente");
            listarClientes();
            limpiarCliente();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar cliente: " + e.getMessage());
        }
    }

    private void limpiarCliente() {
        txtIdCliente.setText("");
        txtNombre.setText("");
        txtApellido.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
    }

    private void agregarServicio() {
        try {
            int idServicio = Integer.parseInt(txtIdServicio.getText());
            String nombreServicio = txtNombreServicio.getText();
            String descripcion = txtDescripcion.getText();
            double precio = Double.parseDouble(txtPrecio.getText());
            int idCliente = Integer.parseInt(txtIdClienteServicio.getText());

            Servicio servicio = new Servicio(idServicio, nombreServicio, descripcion, precio, idCliente);
            servicioDAO.insertar(servicio);

            JOptionPane.showMessageDialog(this, "Servicio agregado correctamente");
            listarServicios();
            limpiarServicio();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al agregar servicio: " + e.getMessage());
        }
    }

    private void listarServicios() {
        modeloServicios.setRowCount(0);

        List<Servicio> lista = servicioDAO.listar();

        for (Servicio s : lista) {
            modeloServicios.addRow(new Object[]{
                    s.getIdServicio(),
                    s.getNombreServicio(),
                    s.getDescripcion(),
                    s.getPrecio(),
                    s.getIdCliente()
            });
        }
    }

    private void actualizarServicio() {
        try {
            int idServicio = Integer.parseInt(txtIdServicio.getText());
            String nombreServicio = txtNombreServicio.getText();
            String descripcion = txtDescripcion.getText();
            double precio = Double.parseDouble(txtPrecio.getText());
            int idCliente = Integer.parseInt(txtIdClienteServicio.getText());

            Servicio servicio = new Servicio(idServicio, nombreServicio, descripcion, precio, idCliente);
            servicioDAO.actualizar(servicio);

            JOptionPane.showMessageDialog(this, "Servicio actualizado correctamente");
            listarServicios();
            limpiarServicio();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar servicio: " + e.getMessage());
        }
    }

    private void eliminarServicio() {
        try {
            int idServicio = Integer.parseInt(txtIdServicio.getText());

            servicioDAO.eliminar(idServicio);

            JOptionPane.showMessageDialog(this, "Servicio eliminado correctamente");
            listarServicios();
            limpiarServicio();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar servicio: " + e.getMessage());
        }
    }

    private void limpiarServicio() {
        txtIdServicio.setText("");
        txtNombreServicio.setText("");
        txtDescripcion.setText("");
        txtPrecio.setText("");
        txtIdClienteServicio.setText("");
    }
}