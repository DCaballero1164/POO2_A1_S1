package cl.speedfast.model;

//Caso Restaurante
public class PedidoComida extends Pedido {
    //No hay variables extras a definir

    //Constructor
    public PedidoComida(int idPedido, String direccionEntrega) {
        super(idPedido, direccionEntrega, "Comida");
    }

    @Override
    public void asignarRepartidor() {
        System.out.println("[Pedido "+getTipoPedido()+ "#" + getIdPedido() + "]");
        System.out.println("Dirección: " + getDireccionEntrega());
        System.out.println("Asignando repartidor...");
        System.out.println("→ Verificando mochila térmica... OK");
        System.out.println("→ Pedido asignado (sin nombre).");
    }

    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("[Pedido Comida #" + getIdPedido() + "]");
        System.out.println("Dirección: " + getDireccionEntrega());
        System.out.println("Asignando repartidor...");
        System.out.println("→ Verificando mochila térmica... OK");
        System.out.println("→ Pedido asignado a " + nombreRepartidor);

    }
}
