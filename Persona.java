
/**
 * Clase que representa a una persona que asiste al museo.
 * Cada persona tiene un nombre, una identificación
 * y puede estar asociada a un único boleto de museo.
 *
 * @author (your name) 
 * @version (21/09/2025)
 */
public class Persona { 
    
    /**Nombre de la persona.*/
    private String nombre;
    
    /**Identificación única de la persona.*/
    private String identificacion;
    
    /**Referencia al boleto de museo asignado a la persona.*/
    private BoletoMuseo miBoleto; 
    
    /**
     * Constructor que crea una persona con nombre e identificación.
     *
     * @param nombre Nombre de la persona.
     * @param ident  Identificación única de la persona.
     */
    public Persona(String nombre, String ident) { 
        this(nombre); 
        identificacion = ident; 
    }   
    
    /**
     * Constructor que crea una persona solo con el nombre.
     * La identificación queda sin asignar hasta que se establezca con
     * {@link #setIdentificacion(String)}.
     *
     * @param nombre Nombre de la persona.
     */
    public Persona(String nombre) { 
        this.nombre = nombre; 
    } 
    
    /**
     * Establece la identificación de la persona.
     *
     * @param pIdentificacion Nueva identificación de la persona.
     */
    public void setIdentificacion(String pIdentificacion) { 
        identificacion = pIdentificacion; 
    } 
    
    /**
     * Asigna un boleto de museo a la persona.
     *
     * @param pMiBoleto Objeto de tipo {@link BoletoMuseo} a asignar.
     */
    public void asignarBoleto(BoletoMuseo pMiBoleto) { 
        miBoleto = pMiBoleto; 
    } 
    
    /**
     * Consulta el número del boleto asignado a la persona.
     *
     * @return Número del boleto, si existe.
     */
    public int consultarMiNumeroDeBoleto() { 
        return miBoleto.getNumeroBoleto(); 
    } 
    
    /**
     * Representación en cadena de la información de la persona,
     * incluyendo nombre, identificación y boleto asignado.
     *
     * @return Una cadena con los detalles de la persona.
     */
    public String toString() { 
        String msg = "Persona\n"; 
        msg += "  Nombre: " + nombre + "\n"; 
        msg += "  Identificacion: " + identificacion + "\n"; 
        if (miBoleto != null) { 
            msg += "  Boleto asignado: #" + miBoleto.getNumeroBoleto() + "\n"; 
    } else { 
        msg += "  Boleto asignado: (ninguno)\n"; 
    } 
    return msg; 
    } 
} 