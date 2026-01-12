# 🧠 Actividad 1 - Semana 1 - Desarrollo Orientado a Objetos II


👤 Autor del proyecto

Nombre completo: Daniel Francisco Caballero Salas

Sección: Programación Orientada a Objetos II

Carrera: Analista Programador Computacional

Sede: Campus Virtual


📘 Descripción general del sistema

El sistema desarrollado corresponde a un modelo de gestión de pedidos de la empresa SpeedFast, integrando principios de programación orientada a objetos como encapsulamiento, herencia, polimorfismo, sobrecarga y sobreescritura.

Su propósito principal es ofrecer una estructura modular que permita:

- Representar entidades del dominio (pedidos de comida, encomienda y express) mediante clases y objetos.

- Incorporar herencia y polimorfismo para diferenciar tipos de pedidos.

- Aplicar sobreescritura de métodos (asignarRepartidor()) en las subclases para personalizar la lógica de asignación.

- Implementar sobrecarga del método asignarRepartidor(String nombreRepartidor) para recibir directamente el nombre del repartidor asignado.

- Separar responsabilidades en paquetes bien definidos (app, model), siguiendo la convención de dominio invertido (cl.speedfast).


🧱 Estructura general del proyecto

El proyecto está organizado en paquetes siguiendo la convención de dominio invertido (cl.speedfast), lo que facilita la escalabilidad y la claridad del código.

```
├── 📂 app/                      # Interfaz de Usuario (Entrada/Salida).
│   └── Main.java                # Punto de entrada. Instancia pedidos y prueba polimorfismo.
│
├── 📂 model/                    # Definición de Objetos de Dominio.
│   ├── Pedido.java              # Superclase base con métodos genéricos y sobrecargados.
│   ├── PedidoComida.java        # Subclase que sobrescribe asignarRepartidor() con lógica de mochila térmica.
│   ├── PedidoEncomienda.java    # Subclase que sobrescribe asignarRepartidor() con validación de peso y embalaje.
│   ├── PedidoExpress.java       # Subclase que sobrescribe asignarRepartidor() con lógica de cercanía y disponibilidad.
```


⚙️ Instrucciones para clonar y ejecutar el proyecto
Clonar el repositorio desde GitHub:

Opcion 1:
 git clone https://github.com/DCaballero1164/POO2_A1_S1.git

Opcion2:
 Archivo .jar en carpeta en main de GitHub -> Ruta: out/artifacts/SpeedFast_jar/SpeedFast.jar

Abrir el proyecto en IntelliJ IDEA (utilizar JDK 17 o superior).

Ejecutar el archivo Main.java desde el package ui.

Visualizar los resultados en la consola.

📌 Repositorio GitHub: https://github.com/DCaballero1164/POO2_A1_S1.git 📅 Fecha de entrega: [12/01/2026]