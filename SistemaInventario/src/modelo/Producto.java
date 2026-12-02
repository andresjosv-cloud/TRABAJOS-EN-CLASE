package modelo;
import java.math.BigDecimal;
import java.time.LocalDate;
public abstract class Producto {
    private final String codigo, nombre;
    private int cantidad;
    private final BigDecimal precio;
    protected Producto(String codigo, String nombre, int cantidad, BigDecimal precio) {
        if (codigo.isBlank() || nombre.isBlank()) throw new IllegalArgumentException("Código y nombre obligatorios");
        if (!codigo.matches("[0-9]+")) throw new IllegalArgumentException("El código debe contener solo números");
        if (!nombre.matches("[\\p{L}]+(?: +[\\p{L}]+)*")) throw new IllegalArgumentException("El nombre debe contener solo letras y espacios");
        if (precio.signum() <= 0) throw new IllegalArgumentException("Precio debe ser positivo");
        this.codigo=codigo; this.nombre=nombre; this.precio=precio; setCantidad(cantidad);
    }
    public String getCodigo(){return codigo;}
    public String getNombre(){return nombre;}
    public int getCantidad(){return cantidad;}
    public BigDecimal getPrecio(){return precio;}
    public void setCantidad(int cantidad){if(cantidad<0) throw new IllegalArgumentException("Cantidad no puede ser negativa"); this.cantidad=cantidad;}
    public BigDecimal valor(){return precio.multiply(BigDecimal.valueOf(cantidad));}
    public abstract boolean caducado(LocalDate fecha);
    public abstract String detalle();
    public String toString(){return codigo+" | "+nombre+" | stock: "+cantidad+" | precio: $"+precio+" | "+detalle();}
}
