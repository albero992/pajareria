public class Pajaro {
    private String especie;
    private String color;
    private double precio;
    private int stock;

    public Pajaro(String especie, String color, double precio, int stock) {
        this.especie = especie;
        this.color = color;
        this.precio = precio;
        this.stock = stock;
    }

    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    @Override
    public String toString() {
        return "Pajaro: " + especie + ", Color: " + color + ", Precio: " + precio + "€, Stock: " + stock;
    }
}
