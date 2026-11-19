import java.util.ArrayList;
import java.util.List;

public class SensorHumo{
    private String ubicacion;
    private List<ObservadorHumo> observadores;
    public SensorHumo(String ubicacion){
        this.ubicacion = ubicacion;
        this.observadores = new ArrayList<>();
    }
    public void suscribir(ObservadorHumo observador){
        if(!observadores.contains(observador)){
            observadores.add(observador);
        }
    }
    public void desuscribir(ObservadorHumo observador){
        observadores.remove(observador);
    }
    //Avisa a todos los sistemas vinculados a este sensor pasando su ubicación
    private void notificar(){
        for(ObservadorHumo observador : observadores){
            observador.actualizar(ubicacion);
        }
    }
    //Simula la detección de humo y dispara la alerta
    public void detectarHumo(){
        System.out.println("\nALERTA: Humo detectado por el sensor de " +ubicacion);
        notificar();
    }
}