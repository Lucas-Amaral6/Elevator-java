import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        Elevator elevator = new Elevator();
        while (true) {
            System.out.println("customer name: (0 to exit) ");
            String nameClient = sc.next();

            if (nameClient.equals("0"))break;

            System.out.printf("%s which floor do you want to go to?\n", nameClient);
            int work = sc.nextInt();

            Pedido pedido = new Pedido(nameClient, work);
            elevator.adicionarPedido(pedido);
            
        }
        elevator.goWorkCliente();
        sc.close();
    }
}
