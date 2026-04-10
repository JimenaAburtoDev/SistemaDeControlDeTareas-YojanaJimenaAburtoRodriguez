package vallegrande.edu.pe.sistemacontrol.Modelo;

public class Tarea {

    private String descripcion;
    private boolean completada;

    public Tarea(String descripcion) {
        this.descripcion = descripcion;
        this.completada = false;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void completar() {
        this.completada = true;
    }

    public void desmarcar() {
        this.completada = false;
    }

    @Override
    public String toString() {
        return (completada ? "✔ COMPLETADA: " : "⏳ PENDIENTE: ") + descripcion;
    }
}