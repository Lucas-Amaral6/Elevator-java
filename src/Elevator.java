import java.util.LinkedList;
import java.util.Queue;

public class Elevator{

    Queue <Pedido> elevadorPedido = new LinkedList<>();

    public void adicionarPedido(Pedido pedido){
        elevadorPedido.add(pedido);
        System.out.printf("order successfully added, customer %s %dth floor\n", pedido.nameClient, pedido.work);
    }

    public void goWorkCliente(){
        while (!elevadorPedido.isEmpty()) {
            Pedido pedidoElevator = elevadorPedido.poll();
            System.out.printf("Customer %s going to the %dth floor\n", pedidoElevator.nameClient, pedidoElevator.work);

            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("All requests were fulfilled");
    }

}