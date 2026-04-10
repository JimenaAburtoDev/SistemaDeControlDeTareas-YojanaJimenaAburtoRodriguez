package vallegrande.edu.pe.sistemacontrol;

import vallegrande.edu.pe.sistemacontrol.Vista.GestorVista;
import vallegrande.edu.pe.sistemacontrol.Controller.TareaController;

public class main {
    public static void main(String[] args) {

        GestorVista vista = new GestorVista();
        new TareaController(vista);
    }
}