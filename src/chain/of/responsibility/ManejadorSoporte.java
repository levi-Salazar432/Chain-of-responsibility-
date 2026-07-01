package chain.of.responsibility;

public abstract class ManejadorSoporte {
   protected ManejadorSoporte siguienteManejador;

   
    public void setSiguiente(ManejadorSoporte siguienteManejador) {
        this.siguienteManejador = siguienteManejador;
    }

    
    public void procesarSolicitud(Solicitud solicitud) {
        if (puedeManejar(solicitud)) {
            atender(solicitud);
        } else if (siguienteManejador != null) {
            System.out.println(getClass().getSimpleName() + " no puede resolverlo. Escalando...");
            siguienteManejador.procesarSolicitud(solicitud);
        } else {
            System.out.println("Error: Ningún nivel de soporte puede resolver la solicitud: " + solicitud.getDescripcion());
        }
    }

    protected abstract boolean puedeManejar(Solicitud solicitud);
    protected abstract void atender(Solicitud solicitud);
}
