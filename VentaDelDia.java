/**
 * Clase que representa las ventas realizadas en un día específico en el museo.
 * Cada venta del día contiene la fecha y la lista de boletos vendidos en esa fecha.
 *
 * @author (your name) 
 * @version (21/09/2025)
 */
import java.time.LocalDate; 
import java.time.format.DateTimeFormatter; 
import java.util.ArrayList; 
import java.util.List; 

public class VentaDelDia { 
    
    /**Fecha en la que se realiza la venta.*/
    private String fechaDeLaVenta; 
    
    /**Lista de boletos vendidos en la fecha correspondiente.*/
    private List<BoletoMuseo> boletosVendidos;  
    
    /**
     * Constructor que crea una venta del día.
     * La fecha se asigna automáticamente como la fecha actual
     * y se inicializa la lista de boletos vendidos.
     */
    public VentaDelDia() { 
        fechaDeLaVenta = establecerFechaDeLaVenta(); 
        boletosVendidos = new ArrayList<>(); 
    } 
    
    /**
     * Registra un boleto dentro de la lista de boletos vendidos en el día.
     *
     * @param boleto Objeto de tipo {@link BoletoMuseo} que se agrega a la venta.
     */
    public void registrarVentaBoleto(BoletoMuseo boleto) { 
        boletosVendidos.add(boleto); 
    } 
    
    /**
     * Calcula el monto total de la venta del día,
     * sumando el precio de todos los boletos vendidos.
     *
     * @return El total de ingresos de la venta del día.
     */
    public double calcularTotalVentaDelDia() { 
        double total = 0.0; 
        for (BoletoMuseo b : boletosVendidos) { 
            total += b.getPrecio(); 
        } 
        return total; 
    } 
    
    /**
     * Establece la fecha de la venta del día.
     *
     * @return Una cadena con la fecha actual en formato yyyy-MM-dd.
     */
    private String establecerFechaDeLaVenta() { 
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd"); 
        return LocalDate.now().format(f); 
    } 
    
    /**
     * Representación en cadena de la información de la venta del día,
     * incluyendo fecha, cantidad de boletos, detalle de cada boleto y total de ingresos.
     *
     * @return Una cadena con el detalle completo de la venta.
     */
    public String toString() { 
        String msg = "VentaDelDia\n"; 
        msg += "  Fecha: " + fechaDeLaVenta + "\n"; 
        msg += "  Cantidad de boletos: " + boletosVendidos.size() + "\n"; 
        msg += "  Detalle:\n"; 
        for (BoletoMuseo b : boletosVendidos) { 
            msg += "    - Boleto #" + b.getNumeroBoleto() + " | " + b.getPrecio() + "\n"; 
        } 
        msg += "  Total: " + calcularTotalVentaDelDia(); 
        return msg; 
    } 
} 