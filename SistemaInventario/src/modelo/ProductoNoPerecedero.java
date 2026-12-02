package modelo;
import java.math.BigDecimal;
import java.time.LocalDate;
public class ProductoNoPerecedero extends Producto {
    public ProductoNoPerecedero(String codigo,String nombre,int cantidad,BigDecimal precio){super(codigo,nombre,cantidad,precio);}
    @Override public boolean caducado(LocalDate fecha){return false;}
    @Override public String detalle(){return "No perecedero";}
}
