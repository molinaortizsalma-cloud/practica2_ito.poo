import java.time.LocalDate;
public class Pedido {
    private Proveedor proveedor;
        private int cantidadPedida;
        private LocalDate fechaPedido;
        private int cantidadRecibida;
        private LocalDate fechaLlegada;

        public Pedido(Proveedor proveedor, int cantidadPedida, LocalDate fechaPedido) {
            this.proveedor = proveedor;
            this.cantidadPedida = cantidadPedida;
            this.fechaPedido = fechaPedido;
        }

        public void registrarLlegada(int cantidad, LocalDate fechaLlegada) {
            this.cantidadRecibida = cantidad;
            this.fechaLlegada = fechaLlegada;
        }

    public Proveedor getproveedor() {
        return proveedor;
    }

    public int obtenerCantidadPedida() {
        return cantidadPedida;
    }

    public LocalDate obtenerFechaPedido() {
        return fechaPedido;
    }
}
