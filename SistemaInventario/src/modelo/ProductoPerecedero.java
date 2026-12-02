package modelo;
import java.math.BigDecimal;
import java.time.LocalDate;
public class ProductoPerecedero extends Producto {
    private final LocalDate fechaCaducidad;
    public ProductoPerecedero(String codigo,String nombre,int cantidad,BigDecimal precio,LocalDate fechaCaducidad){super(codigo,nombre,cantidad,precio); this.fechaCaducidad=java.util.Objects.requireNonNull(fechaCaducidad);}
    @Override public boolean caducado(LocalDate fecha){return fechaCaducidad.isBefore(fecha);}
    @Override public String detalle(){return "Perecedero | vence: "+fechaCaducidad;}
}
