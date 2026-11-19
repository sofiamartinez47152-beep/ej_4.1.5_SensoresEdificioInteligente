public class SistemaRociadores implements ObservadorHumo{
    @Override
    public void actualizar(String ubicacion){
        System.out.println("Sistema de Rociadores: Abriendo válvulas de agua en " +ubicacion);
    }
}
