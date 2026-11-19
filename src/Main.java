public class Main {
    public static void main(String[] args){
        BusEventos bus = new BusEventos();
        //Instancio los microservicios
        ObservadorEvento email = new ServicioEmail();
        ObservadorEvento facturacion = new ServicioFacturacion();
        ObservadorEvento analiticas = new ServicioAnaliticas();
        //Registro cada servicio solo en los eventos que le interesan
        bus.suscribir("UsuarioRegistrado", email);
        bus.suscribir("UsuarioRegistrado", analiticas);

        bus.suscribir("PagoAprobado", analiticas); // Este va a fallar a propósito
        bus.suscribir("PagoAprobado", facturacion);
        bus.suscribir("PagoAprobado", email);

        //Evento 1: Solo lo reciben Email y Analíticas (Facturación no está suscripto)
        bus.publicar(new Evento("UsuarioRegistrado", "usuario=sofia@mail.com"));
        //Evento 2: Analíticas falla, pero el bus captura el error y Facturación + Email lo reciben igual
        bus.publicar(new Evento("PagoAprobado", "orden=1045, monto=$15000"));
    }
}