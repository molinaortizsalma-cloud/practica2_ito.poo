import java.time.LocalDate;
import java.util.ArrayList;
public class Mercancia {
    private String nombre;
    private int existencia;
    private LocalDate fechaUltimaEntrada;
    private int puntoReorden;

    private ArrayList<Proveedor> proveedores;
    private ArrayList<Pedido> pedidos;

    public Mercancia(String nombre, int existencia, int puntoReorden) {
        this.nombre = nombre;
        this.existencia = existencia;
        this.puntoReorden = puntoReorden;
        proveedores = new ArrayList<>();
        pedidos = new ArrayList<>();
    }

    public void agregarProveedor(Proveedor proveedor) {
        proveedores.add(proveedor);
    }

    public void hacerPedido(Proveedor proveedor, int cantidad, LocalDate fecha) {
        Pedido pedido = new Pedido(proveedor, cantidad, fecha);
        pedidos.add(pedido);
    }

    public void registrarLlegada(int cantidad, LocalDate fecha) {
        existencia += cantidad;
        fechaUltimaEntrada = fecha;
    }

    public String getNombre() {
        return nombre;
    }

    public int getExistencia() {
        return existencia;
    }
}

