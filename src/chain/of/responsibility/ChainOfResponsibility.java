package chain.of.responsibility;

public class ChainOfResponsibility {
    
  public static void main(String[] args) {
        // 1. Instanciar los eslabones de la cadena
        ManejadorSoporte basico = new SoporteBasico();
        ManejadorSoporte tecnico = new SoporteTecnico();
        ManejadorSoporte director = new DirectorTI();

        // 2. Configurar la secuencia de la cadena (Basico -> Tecnico -> Director)
        basico.setSiguiente(tecnico);
        tecnico.setSiguiente(director);

        // 3. Crear diferentes tipos de solicitudes
        Solicitud s1 = new Solicitud("Cambio de contraseña de usuario", 1);
        Solicitud s2 = new Solicitud("Fallo en la conexión JDBC de la Base de Datos", 2);
        Solicitud s3 = new Solicitud("Caída total del servidor principal de producción", 3);
        Solicitud s4 = new Solicitud("Solicitud sin clasificar", 99);

        // 4. Enviar las solicitudes siempre al primer eslabón
        System.out.println("--- Procesando Solicitud 1 ---");
        basico.procesarSolicitud(s1);

        System.out.println("\n--- Procesando Solicitud 2 ---");
        basico.procesarSolicitud(s2);

        System.out.println("\n--- Procesando Solicitud 3 ---");
        basico.procesarSolicitud(s3);
        
        System.out.println("\n--- Procesando Solicitud 4 ---");
        basico.procesarSolicitud(s4);
    }
}
