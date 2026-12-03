package tienda;

public class CalculadoraPrecios {
	public static double calcularIVA(double precio) {
        return precio * 0.21;
    }

    public static double calcularPrecioFinal(double precio) {
        return precio + calcularIVA(precio);
    }
    public static double aplicarDescuento(double precio, double porcentaje) {
        return precio - (precio * (porcentaje / 100.0));
    }
    public static double calcularTotalCompra(double precioUnitario, int cantidad) {
        return precioUnitario * cantidad;
    }
    public static void main(String[] args) {
        double precio = 100;
        System.out.println("Precio base: " + precio);
        System.out.println("IVA: " + calcularIVA(precio));
        System.out.println("Precio final: " + calcularPrecioFinal(precio));
    }
	public static void mostrarBienvenida() {
        System.out.println("Bienvenido a nuestra tienda");
    }
}
