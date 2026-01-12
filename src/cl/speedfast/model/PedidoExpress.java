package cl.speedfast.model;

//Caso supermercado o farmacia
public class PedidoExpress extends Pedido {

    public PedidoExpress(int idPedido, String direccionEntrega) {
        super(idPedido, direccionEntrega, "Express");
    }

    @Override
    public void asignarRepartidor() {
        System.out.println("[Pedido "+getTipoPedido()+ "#" + getIdPedido() + "]");
        System.out.println("Dirección: " + getDireccionEntrega());
        System.out.println("Asignando repartidor...");
        System.out.println("→ Repartidor más cercano con disponibilidad inmediata encontrado.");
        System.out.println("→ Pedido asignado (sin nombre).");
    }

    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("[Pedido Express #" + getIdPedido() + "]");
        System.out.println("Dirección: " + getDireccionEntrega());
        System.out.println("Asignando repartidor...");
        System.out.println("→ Repartidor más cercano con disponibilidad inmediata encontrado.");
        System.out.println("→ Pedido asignado a " + nombreRepartidor);
    }


}
