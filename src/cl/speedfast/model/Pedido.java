package cl.speedfast.model;

public class Pedido {

    //Definicion de variables
    private int idPedido;
    private String direccionEntrega;
    private String tipoPedido;

    //Constructor de la clase Pedido
    public Pedido(int idPedido, String direccionEntrega, String tipoPedido) {
        this.idPedido = idPedido;
        this.direccionEntrega = direccionEntrega;
        this.tipoPedido = tipoPedido;
    }

    //Getters
    public int getIdPedido() {
        return idPedido;
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    public String getTipoPedido() {
        return tipoPedido;
    }

    //Metodo para asignar repartidor
    public void asignarRepartidor(){
        System.out.println("Asignando repartidor...");
        System.out.println("→ Pedido asignado.");
    }

    //Metodo para asignar repartidor
    public void asignarRepartidor(String nombre){
        System.out.println("Asignando repartidor...");
        System.out.println("→ Pedido asignado a "+nombre);
    }

    //Metodo toString
    @Override
    public String toString() {
        return "Pedido{" +
                "direccionEntrega='" + getDireccionEntrega() + '\'' +
                ", idPedido='" + getIdPedido() + '\'' +
                ", tipoPedido='" + getTipoPedido() + '\'' +
                '}';
    }
}
