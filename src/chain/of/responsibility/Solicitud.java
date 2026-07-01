package chain.of.responsibility;

public class Solicitud {
    private String descripcion;
    private int nivelUrgencia; // 1: Básico, 2: Técnico, 3: Crítico

    public Solicitud(String descripcion, int nivelUrgencia) {
        this.descripcion = descripcion;
        this.nivelUrgencia = nivelUrgencia;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getNivelUrgencia() {
        return nivelUrgencia;
    }
}
