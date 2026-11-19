public class Main {
    public static void main(String[] args) {
        //Varios sensores (múltiples sujetos observables)
        SensorHumo sensorPiso1 = new SensorHumo("Piso 1 - Cocina");
        SensorHumo sensorPiso2 = new SensorHumo("Piso 2 - Servidores");
        //Creo los sistemas de respuesta
        ObservadorHumo centralAlarmas = new CentralAlarmas();
        ObservadorHumo conserjeria = new ServicioConserjeria();
        ObservadorHumo rociadoresPiso1 = new SistemaRociadores();
        ObservadorHumo rociadoresPiso2 = new SistemaRociadores();
        //Central de alarmas y conserjería escuchan ambos sensores a la vez
        sensorPiso1.suscribir(centralAlarmas);
        sensorPiso1.suscribir(conserjeria);
        sensorPiso1.suscribir(rociadoresPiso1);

        sensorPiso2.suscribir(centralAlarmas);
        sensorPiso2.suscribir(conserjeria);
        sensorPiso2.suscribir(rociadoresPiso2);
        //Simulación de humo en el piso 1
        sensorPiso1.detectarHumo();
        //Simulación de humo en el piso 2
        sensorPiso2.detectarHumo();
    }
}