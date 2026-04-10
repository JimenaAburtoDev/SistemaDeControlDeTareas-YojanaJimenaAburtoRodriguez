package vallegrande.edu.pe.sistemacontrol.Vista;

import vallegrande.edu.pe.sistemacontrol.Modelo.Tarea;

import javax.swing.*;
import java.awt.*;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class GestorVista extends JFrame {

    public JTextField txtTarea;
    public JButton btnAgregar, btnEliminar, btnCompletar;
    public JList<Tarea> lista;
    public DefaultListModel<Tarea> modeloLista;
    public JLabel lblTotal;
    public JComboBox<String> filtro;

    public GestorVista() {
        setTitle("Gestor de Tareas");
        setSize(500, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {}

        setLayout(new BorderLayout(10,10));

        // 🔹 PANEL SUPERIOR
        JPanel top = new JPanel(new BorderLayout(5,5));
        txtTarea = new JTextField();
        txtTarea.setFont(new Font("Arial", Font.PLAIN, 14));
        top.add(txtTarea, BorderLayout.CENTER);

        btnAgregar = new JButton("Agregar");
        btnAgregar.setBackground(new Color(46, 204, 113));
        btnAgregar.setForeground(Color.WHITE);
        top.add(btnAgregar, BorderLayout.EAST);

        add(top, BorderLayout.NORTH);

        // 🔹 LISTA
        modeloLista = new DefaultListModel<>();
        lista = new JList<>(modeloLista);
        lista.setFont(new Font("Arial", Font.BOLD, 14));
        add(new JScrollPane(lista), BorderLayout.CENTER);

        // 🔹 PANEL INFERIOR
        JPanel bottom = new JPanel(new GridLayout(2,1));

        JPanel botones = new JPanel();
        btnEliminar = new JButton("Eliminar");
        btnCompletar = new JButton("Completar / Desmarcar");

        botones.add(btnEliminar);
        botones.add(btnCompletar);

        bottom.add(botones);

        JPanel info = new JPanel();

        lblTotal = new JLabel("Total: 0");

        filtro = new JComboBox<>(new String[]{
                "Todas", "Pendientes", "Completadas"
        });

        info.add(lblTotal);
        info.add(new JLabel("Filtro: "));
        info.add(filtro);

        bottom.add(info);

        add(bottom, BorderLayout.SOUTH);

        setVisible(true);
    }
}