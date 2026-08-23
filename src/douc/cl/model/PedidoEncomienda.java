package douc.cl.model;
import douc.cl.service.Pedido;

public class PedidoEncomienda extends Pedido {
    public PedidoEncomienda(int idPedido, String direccion, double distaciaKm) {
        super(idPedido, direccion, distaciaKm);
    }

    @Override
    public int calcularTiempoEntrega() {
        int tiempoInicial = 20;
        double minutosKl = 1.5;

        double minutoExtra = minutosKl * distaciaKm;
        int tiempoFinal = tiempoInicial + (int) Math.round(minutoExtra);

        return tiempoFinal;
    }
}
