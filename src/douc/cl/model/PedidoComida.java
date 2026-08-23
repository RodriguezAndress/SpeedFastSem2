package douc.cl.model;
import douc.cl.service.Pedido;

public class PedidoComida extends Pedido {


    public PedidoComida(int idPedido, String direccion, double distaciaKm) {
        super(idPedido, direccion, distaciaKm);
    }

    @Override
    public int calcularTiempoEntrega() {
        int tiempoInicial = 15;
        int minutosKl = 2;

        int tiempoFinal = tiempoInicial + (int) (minutosKl * distaciaKm);

        return tiempoFinal;
    }
}
