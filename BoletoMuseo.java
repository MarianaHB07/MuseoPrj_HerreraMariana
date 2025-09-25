
/**
 * Clase que representa un boleto de museo.
 * Cada boleto contiene un precio, un número único consecutivo
 * y la fecha en que fue emitido.
 *
 * 
 * @author (your name) 
 * @version (21/09/2025)
 * 
 */

import java.time.LocalDate; 
import java.time.format.DateTimeFormatter; 

    
public class BoletoMuseo
{ 
    /**Precio del boleto.*/
    private double precio; 
    
    /**Número único del boleto.*/
    private int numeroBoleto; 
    
    /**Fecha de emisión del boleto.*/
    private String fechaEmision;
    
    /**Contador de boletos creados.*/
    private static int contador = 0; 
    
    /**    
     * Constructor que crea un nuevo boleto de museo con un precio específico.
     * El número de boleto se genera automáticamente en orden secuencial,
     * y la fecha de emisión corresponde a la fecha actual del sistema.
     *
     * @param precio Precio del boleto.
     */
    
    public BoletoMuseo(double precio) { 
        this.precio = precio; 
        contador++; 
        this.numeroBoleto = contador; 
        this.fechaEmision = establecerFechaEmisionBoleto(); 
    } 
    
    /**
     * Método auxiliar para establecer la fecha de emisión del boleto.
     *
     * @return La fecha de emisión en formato yyyy-MM-dd.
     */
    
    private String establecerFechaEmisionBoleto() { 
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd"); 
        return LocalDate.now().format(f); 
    } 
    
     /**
     * Devuelve el total de boletos creados.
     *
     * @return Cantidad de boletos emitidos hasta el momento.
     */
    public static int getContador() { 
        return contador; 
    } 
    
    /**
     * Devuelve el número único de un boleto.
     *
     * @return Número de boleto.
     */
    public int getNumeroBoleto() { 
        return numeroBoleto;  
    } 
    
    /**
     * Devuelve el precio de este boleto.
     *
     * @return Precio del boleto.
     */
    public double getPrecio() { 
        return precio;  
    } 
    
     /**
     * Representación en cadena del boleto de museo,
     * incluyendo número, precio y fecha de emisión.
     *
     * @return Una cadena con la información detallada del boleto.
     */
    public String toString() { 
        String msg = "BoletoMuseo\n"; 
        msg += "  Numero: " + numeroBoleto + "\n"; 
        msg += "  Precio: " + precio + "\n"; 
        msg += "  Fecha Emision: " + fechaEmision; 
        return msg; 
    } 
}