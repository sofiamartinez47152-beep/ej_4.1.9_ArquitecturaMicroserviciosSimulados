//Representa el mensaje estructurado que viaja por el bus de eventos
public class Evento{
    private String tipo;
    private String payload; //Datos del evento (ej: JSON o texto con la info)

    public Evento(String tipo, String payload){
        this.tipo = tipo;
        this.payload = payload;
    }
    public String getTipo(){
        return tipo;
    }
    public String getPayload(){
        return payload;
    }
}