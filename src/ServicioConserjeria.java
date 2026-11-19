public class ServicioConserjeria implements ObservadorHumo {
    @Override
    public void actualizar(String ubicacion){
        System.out.println("Conserjería: Alerta recibida de incendio en " +ubicacion+ ". Desbloqueando salidas.");
    }
}