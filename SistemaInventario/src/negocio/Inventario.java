package negocio;
import modelo.Producto;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDate;
public class Inventario {
    private final List<Producto> productos=new ArrayList<>();
    private final int capacidad;
    public Inventario(int capacidad){this.capacidad=capacidad;}
    public Producto buscar(String codigo){return productos.stream().filter(p->p.getCodigo().equalsIgnoreCase(codigo)).findFirst().orElseThrow(()->new IllegalArgumentException("Producto no encontrado"));}
    public void registrar(Producto p){
        if(productos.stream().anyMatch(x->x.getCodigo().equalsIgnoreCase(p.getCodigo()))) throw new IllegalArgumentException("Código duplicado");
        if((long) unidades()+p.getCantidad()>capacidad) throw new IllegalArgumentException("Capacidad excedida");
        productos.add(p);
    }
    private int unidades(){return productos.stream().mapToInt(Producto::getCantidad).sum();}
    public void actualizar(String codigo,int cantidad){Producto p=buscar(codigo); if((long)unidades()-p.getCantidad()+cantidad>capacidad) throw new IllegalArgumentException("Capacidad excedida"); p.setCantidad(cantidad);}
    public void eliminar(String codigo){productos.remove(buscar(codigo));}
    public List<Producto> listar(){return List.copyOf(productos);}
    public List<Producto> caducados(LocalDate fecha){return productos.stream().filter(p->p.caducado(fecha)).toList();}
    public BigDecimal valorTotal(){return productos.stream().map(Producto::valor).reduce(BigDecimal.ZERO,BigDecimal::add);}
}
