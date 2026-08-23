import douc.cl.model.PedidoComida;
import douc.cl.model.PedidoEncomienda;
import douc.cl.model.PedidoExpress;
import douc.cl.service.Pedido;

public class Main {
    public static void main(String[] args) {

        Pedido[] pedidos = {
                new PedidoComida(4714, "Sta Elena 266", 3.3),
                new PedidoEncomienda(2580, "Makena 100", 5.2),
                new PedidoExpress(0424, "Alamos 141", 2.3)
        };

        System.out.println("...~~~ SpeedFast ~~~...");
        for (Pedido pedido : pedidos) {
            pedido.mostrarResumen();

            System.out.println("Su pedido llegará en: " + pedido.calcularTiempoEntrega() +(" Min.\n") );

        }
    }
}