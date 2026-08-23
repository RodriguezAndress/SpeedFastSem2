package douc.cl.service;

public abstract class Pedido {
    protected int idPedido;
    protected String direccion;
    protected double distaciaKm;

    public Pedido(int idPedido, String direccion, double distaciaKm) {
        this.idPedido = idPedido;
        this.direccion = direccion;
        this.distaciaKm = distaciaKm;
    }

    public void mostrarResumen(){
        System.out.println("*** Resumen de Pedido ***");
        System.out.println("Pedido N°: " + idPedido);
        System.out.println("Direccion: " + direccion);
        System.out.println("Distacia: " + distaciaKm +("Km"));
    }

    public abstract int calcularTiempoEntrega();

}
