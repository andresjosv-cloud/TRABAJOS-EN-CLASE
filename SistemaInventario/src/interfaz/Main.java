package interfaz;
import modelo.*;
import negocio.Inventario;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDate;
public class Main {
    private static final Scanner sc=new Scanner(System.in);
    private static String leer(String campo){System.out.print(campo+": "); if(!sc.hasNextLine()) throw new NoSuchElementException(); String s=sc.nextLine().trim(); if(s.isEmpty()) throw new IllegalArgumentException(campo+" es obligatorio");
        if(campo.equals("Código") && !s.matches("[0-9]+")) throw new IllegalArgumentException("El código debe contener solo números");
        if(campo.equals("Nombre") && !s.matches("[\\p{L}]+(?: +[\\p{L}]+)*")) throw new IllegalArgumentException("El nombre debe contener solo letras y espacios");
        return s;}
    private static int entero(String campo){return Integer.parseInt(leer(campo));}
    private static void mostrar(List<Producto> lista){if(lista.isEmpty()) System.out.println("No hay productos"); else lista.forEach(System.out::println);}
    public static void main(String[] args){
        Inventario inv=new Inventario(500);
        while(true){
            System.out.println("\n1 Registrar | 2 Listar | 3 Buscar | 4 Actualizar | 5 Eliminar | 6 Caducados | 7 Valor | 8 Salir");
            try {
                switch(leer("Opción")){
                    case "1":
                        String codigo=leer("Código"), nombre=leer("Nombre"); int cantidad=entero("Cantidad"); BigDecimal precio=new BigDecimal(leer("Precio")); System.out.println("P - Perecedero (con fecha de caducidad, ejemplo: leche)"); System.out.println("N - No perecedero (sin fecha de caducidad en el sistema, ejemplo: arroz)"); String tipo=leer("Tipo (P/N)");
                        Producto p;
                        if(tipo.equalsIgnoreCase("P")) p=new ProductoPerecedero(codigo,nombre,cantidad,precio,LocalDate.parse(leer("Caducidad (AAAA-MM-DD)")));
                        else if(tipo.equalsIgnoreCase("N")) p=new ProductoNoPerecedero(codigo,nombre,cantidad,precio);
                        else throw new IllegalArgumentException("Tipo inválido: escriba P para perecedero o N para no perecedero");
                        inv.registrar(p); System.out.println("Producto registrado"); break;
                    case "2": mostrar(inv.listar()); break;
                    case "3": System.out.println(inv.buscar(leer("Código"))); break;
                    case "4": inv.actualizar(leer("Código"),entero("Nueva cantidad")); System.out.println("Stock actualizado"); break;
                    case "5": inv.eliminar(leer("Código")); System.out.println("Producto eliminado"); break;
                    case "6": mostrar(inv.caducados(LocalDate.now())); break;
                    case "7": System.out.println("Valor total: $"+inv.valorTotal()); break;
                    case "8": System.out.println("Hasta luego"); return;
                    default: System.out.println("Opción inválida");
                }
            } catch(NoSuchElementException e){return;} catch(NumberFormatException e){System.out.println("Error: número inválido");} catch(java.time.format.DateTimeParseException e){System.out.println("Error: fecha inválida");} catch(IllegalArgumentException e){System.out.println("Error: "+e.getMessage());}
        }
    }
}
