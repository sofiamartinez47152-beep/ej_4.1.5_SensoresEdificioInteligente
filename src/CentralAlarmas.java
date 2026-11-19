class CentralAlarmas implements ObservadorHumo{
    @Override
    public void actualizar(String ubicacion){
        System.out.println("Central de Alarmas: Activando sirenas de emergencia en " +ubicacion);
    }
}