import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class BusEventos{
    //Uso ConcurrentHashMap y CopyOnWriteArrayList para soportar alta concurrencia de forma segura
    private Map<String, List<ObservadorEvento>> suscriptoresPorTipo;

    public BusEventos(){
        this.suscriptoresPorTipo = new ConcurrentHashMap<>();
    }
    public void suscribir(String tipoEvento, ObservadorEvento observador){
        if(observador == null){
            return;
        }
        //Si no existe la lista para ese tipo de evento, la crea automáticamente
        suscriptoresPorTipo.computeIfAbsent(tipoEvento, k -> new CopyOnWriteArrayList<>());

        List<ObservadorEvento> lista = suscriptoresPorTipo.get(tipoEvento);
        if(!lista.contains(observador)){
            lista.add(observador);
        }
    }
    public void desuscribir(String tipoEvento, ObservadorEvento observador){
        List<ObservadorEvento> lista = suscriptoresPorTipo.get(tipoEvento);
        if(lista != null){
            lista.remove(observador);
        }
    }
    public void publicar(Evento evento){
        System.out.println("\n[BusEventos] Publicando evento: " +evento.getTipo()+ " | Datos: " +evento.getPayload());
        //Busco solo los servicios que están escuchando este tipo de evento
        List<ObservadorEvento> lista = suscriptoresPorTipo.get(evento.getTipo());
        if(lista == null || lista.isEmpty()){
            return;
        }
        for(ObservadorEvento observador : lista){
            //Envuelvo cada llamada en try-catch para que si un servicio tira error, no frene a los demás
            try{
                observador.actualizar(evento);
            }catch(Exception e){
                System.err.println("[BusEventos] Error en un suscriptor al procesar '" +evento.getTipo()+ "': " +e.getMessage());
            }
        }
    }
}