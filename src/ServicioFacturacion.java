public class ServicioFacturacion implements ObservadorEvento {
    @Override
    public void actualizar(Evento evento){
        System.out.println("Servicio Facturación - 'Generando comprobante' para: " +evento.getPayload());
    }
}