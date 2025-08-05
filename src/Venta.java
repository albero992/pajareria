import java.util.ArrayList;

public class Venta {
    private Cliente cliente;
    private ArrayList<Pajaro> lineasDeVenta;
    private String fecha;

    public Venta(Cliente cliente, String fecha) {
        this.cliente = cliente;
        this.fecha = fecha;
        this.lineasDeVenta = new ArrayList<>();
    }

    public void añadirPajaro(Pajaro pajaro) {
        lineasDeVenta.add(pajaro);
    }

    public double calcularTotal() {
        double total = 0;
        for (Pajaro p : lineasDeVenta) {
            total += p.getPrecio();
        }
        return total;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public ArrayList<Pajaro> getLineasDeVenta() {
        return lineasDeVenta;
    }

    @Override
    public String toString() {
        return "Venta a " + cliente.getNombre() + " el " + fecha + " | Total: " + calcularTotal() + "€";
    }
}

