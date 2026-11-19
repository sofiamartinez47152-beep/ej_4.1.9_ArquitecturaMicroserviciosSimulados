public class ServicioAnaliticas implements ObservadorEvento {
    @Override
    public void actualizar(Evento evento){
        //Simulo un fallo a propósito para comprobar que el bus no se cae ni frena a los otros servicios
        if(evento.getTipo().equals("PagoAprobado")){
            throw new RuntimeException("Fallo de conexión con la base de datos de métricas");
        }
        System.out.println("Servicio Analíticas - 'Registrando evento': " +evento.getTipo());
    }
}