package com.unal.poo.Actividad5_EPR_JGH;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;
        
public class VistaCRUD extends JFrame {
    private JTextField txtNombre;
    private JTextField txtTelefono;

    private JButton btnAgregar;
    private JButton btnBuscar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnMostrar;

    private JTable tabla;

    private DefaultTableModel modelo;

    private ArchivoContactos archivo;
    
    // Constructor
    public VistaCRUD() {

        try {
            UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception e) {
        }

        archivo = new ArchivoContactos();

        setTitle("CRUD Contactos");

        setSize(700,500);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        iniciarComponentes();
    }
    
    // Metodo iniciar componentes
    private void iniciarComponentes() {

        JPanel superior = new JPanel();

        superior.setBorder(
                BorderFactory.createTitledBorder("Datos del Contacto")
        );

        superior.add(new JLabel("Nombre"));

        txtNombre = new JTextField(15);
    
        superior.add(txtNombre);

        superior.add(new JLabel("Teléfono"));

        txtTelefono = new JTextField(15);

        superior.add(txtTelefono);

        add(superior, BorderLayout.NORTH);
        
        JPanel botones = new JPanel();
        
        // Botones
        
        btnAgregar = new JButton("Agregar");
    
        btnBuscar = new JButton("Buscar");

        btnActualizar = new JButton("Actualizar");
    
        btnEliminar = new JButton("Eliminar");

        btnMostrar = new JButton("Mostrar");

        botones.add(btnAgregar);
    
        botones.add(btnBuscar);

        botones.add(btnActualizar);

        botones.add(btnEliminar);

        botones.add(btnMostrar);

        add(botones, BorderLayout.SOUTH);
        
        // Tabla
        
        modelo = new DefaultTableModel();

        modelo.addColumn("Nombre");

        modelo.addColumn("Teléfono");

        tabla = new JTable(modelo);

        JScrollPane scroll = new JScrollPane(tabla);

        add(scroll, BorderLayout.CENTER);
        
        cargarTabla();

        eventos();
          
    }
    
        // Metodo eventos
        private void eventos() {

        btnAgregar.addActionListener(e -> {

            String nombre = txtNombre.getText().trim();
            String telefono = txtTelefono.getText().trim();

            if (nombre.isEmpty() || telefono.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Complete todos los campos."
                );
                return;
            }

            Contacto contacto = new Contacto(nombre, telefono);

            if (archivo.agregarContacto(contacto)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Contacto agregado correctamente."
                );

                limpiarCampos();
                cargarTabla();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "El contacto ya existe."
                );
            }

        });

        btnBuscar.addActionListener(e -> {

            String nombre = txtNombre.getText().trim();

            Contacto contacto = archivo.buscarContacto(nombre);

            if (contacto != null) {

                txtTelefono.setText(contacto.getTelefono());

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Contacto no encontrado."
                );
            }

        });

        btnActualizar.addActionListener(e -> {

            String nombre = txtNombre.getText().trim();
            String telefono = txtTelefono.getText().trim();

            if (archivo.actualizarContacto(nombre, telefono)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Contacto actualizado."
                );

                limpiarCampos();
                cargarTabla();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "No existe el contacto."
                );
            }

        });

 
        btnEliminar.addActionListener(e -> {

            String nombre = txtNombre.getText().trim();

            if (archivo.eliminarContacto(nombre)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Contacto eliminado."
                );

                limpiarCampos();
                cargarTabla();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "No existe el contacto."
                );
            }

        });

        
        btnMostrar.addActionListener(e -> {

            cargarTabla();

        });

    }
    
    // Metodo cargar tabla
    private void cargarTabla() {

        modelo.setRowCount(0);

        ArrayList<Contacto> lista =
                archivo.listarContactos();

        for (Contacto contacto : lista) {

            modelo.addRow(new Object[]{

                contacto.getNombre(),
                contacto.getTelefono()
                
            });

        }

    }
    
    // Metodo limpiar campos
    private void limpiarCampos() {

        txtNombre.setText("");

        txtTelefono.setText("");

        txtNombre.requestFocus();

    }
      
}
