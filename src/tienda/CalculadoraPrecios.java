package tienda;

public class CalculadoraPrecios {
	public static double calcularIVA(double precio) {
        return precio * 0.21;
    }
	public static double calcularEnvioCondicional(double importe) {
        if (importe >= 50.0) {
            return 0.0;
        }
        return 5.0;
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
        System.out.println("Envío 30€: " + calcularEnvioCondicional(30));
        System.out.println("Envío 50€: " + calcularEnvioCondicional(50));
        System.out.println("Envío 100€: " + calcularEnvioCondicional(100));
    }
	public static void mostrarBienvenida() {
        System.out.println("Bienvenido a nuestra tienda");
    }
}
