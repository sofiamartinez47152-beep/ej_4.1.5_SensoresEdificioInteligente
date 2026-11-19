//Interfaz común para cualquiera de los sistemas que tenga que reaccionar ante una alerta de humo
public interface ObservadorHumo{
    void actualizar(String ubicacion);
}