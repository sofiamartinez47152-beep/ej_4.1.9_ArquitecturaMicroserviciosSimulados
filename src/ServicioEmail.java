public class ServicioEmail implements ObservadorEvento {
    @Override
    public void actualizar(Evento evento){
        System.out.println("Servicio Email - 'Procesando' '" +evento.getTipo()+ "' con datos: " +evento.getPayload());
    }
}