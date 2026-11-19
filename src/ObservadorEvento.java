//Interfaz que implementan todos los microservicios que quieran escuchar el bus
public interface ObservadorEvento{
    void actualizar(Evento evento);
}