package chain.of.responsibility;

class SoporteBasico  extends ManejadorSoporte{

    @Override
    protected boolean puedeManejar(Solicitud solicitud) {
        return solicitud.getNivelUrgencia() == 1;
    }

    @Override
    protected void atender(Solicitud solicitud) {
        System.out.println("[Nivel 1] Soporte Básico resolvió: " + solicitud.getDescripcion());
    }
}

class SoporteTecnico extends ManejadorSoporte {
    @Override
    protected boolean puedeManejar(Solicitud solicitud) {
        return solicitud.getNivelUrgencia() == 2;
    }

    @Override
    protected void atender(Solicitud solicitud) {
        System.out.println("[Nivel 2] Soporte Técnico resolvió: " + solicitud.getDescripcion());
    }
}

class DirectorTI extends ManejadorSoporte {
    @Override
    protected boolean puedeManejar(Solicitud solicitud) {
        return solicitud.getNivelUrgencia() == 3;
    }

    @Override
    protected void atender(Solicitud solicitud) {
        System.out.println("[Nivel 3] El Director de TI resolvió de emergencia: " + solicitud.getDescripcion());
    }
}
