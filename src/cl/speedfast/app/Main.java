package cl.speedfast.app;

import cl.speedfast.model.PedidoComida;
import cl.speedfast.model.PedidoEncomienda;
import cl.speedfast.model.PedidoExpress;

public class Main {

    public static void main(String[] args) {

        //Se crea la instancia de los objetos
        PedidoComida comida = new PedidoComida(1,"Avenida Evergreen 742, Springfield");
        PedidoEncomienda encomienda = new PedidoEncomienda(2,"Avenida Principal 123, Santiago");
        PedidoExpress express = new PedidoExpress(3,"Avenida Valparaiso 1001, Villa Alemana");

        //Se llama al metodo asignarRepartidor() segun el tipo de pedido
        comida.asignarRepartidor("Juan Perez");
        System.out.println();

        encomienda.asignarRepartidor("Camila Soto");
        System.out.println();

        express.asignarRepartidor("Luis Díaz");
        System.out.println();
    }
}
