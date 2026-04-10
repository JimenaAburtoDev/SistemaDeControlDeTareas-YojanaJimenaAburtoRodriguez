package vallegrande.edu.pe.sistemacontrol.Controller;

import vallegrande.edu.pe.sistemacontrol.Modelo.Tarea;
import vallegrande.edu.pe.sistemacontrol.Vista.GestorVista;

import javax.swing.*;
import java.util.ArrayList;

public class TareaController {

    private GestorVista vista;
    private ArrayList<Tarea> tareas;

    public TareaController(GestorVista vista) {
        this.vista = vista;
        this.tareas = new ArrayList<>();

        eventos();
    }

    private void eventos() {

        vista.btnAgregar.addActionListener(e -> agregar());
        vista.btnEliminar.addActionListener(e -> eliminar());
        vista.btnCompletar.addActionListener(e -> completar());
        vista.filtro.addActionListener(e -> actualizarLista());

        vista.lista.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    completar();
                }
            }
        });
    }

    private void agregar() {
        String texto = vista.txtTarea.getText().trim();

        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "⚠ No puedes agregar tarea vacía");
            return;
        }

        tareas.add(new Tarea(texto));
        vista.txtTarea.setText("");
        actualizarLista();
    }

    private void eliminar() {
        int index = vista.lista.getSelectedIndex();

        if (index == -1) {
            JOptionPane.showMessageDialog(vista, "⚠ Selecciona una tarea");
            return;
        }

        tareas.remove(index);
        actualizarLista();
    }

    private void completar() {
        int index = vista.lista.getSelectedIndex();

        if (index == -1) {
            JOptionPane.showMessageDialog(vista, "⚠ Selecciona una tarea");
            return;
        }

        Tarea t = tareas.get(index);


        if (t.isCompletada()) {
            t.desmarcar();
        } else {
            t.completar();
        }

        actualizarLista();
    }

    private void actualizarLista() {
        vista.modeloLista.clear();

        String opcion = (String) vista.filtro.getSelectedItem();
        int contador = 0;

        for (Tarea t : tareas) {

            if (opcion.equals("Pendientes") && t.isCompletada()) continue;
            if (opcion.equals("Completadas") && !t.isCompletada()) continue;

            vista.modeloLista.addElement(t);
            contador++;
        }

        vista.lblTotal.setText("Mostrando: " + contador + " / Total: " + tareas.size());
    }
}