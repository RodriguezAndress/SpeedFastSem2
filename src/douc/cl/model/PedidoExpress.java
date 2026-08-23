package douc.cl.model;
import douc.cl.service.Pedido;

public class PedidoExpress extends Pedido {
    public PedidoExpress(int idPedido, String direccion, double distaciaKm) {
        super(idPedido, direccion, distaciaKm);
    }

    @Override
    public int calcularTiempoEntrega() {
        int tiempoInicial = 10;
        if(distaciaKm > 5){
            tiempoInicial = tiempoInicial + 5;
        }
        return tiempoInicial;
    }
}
