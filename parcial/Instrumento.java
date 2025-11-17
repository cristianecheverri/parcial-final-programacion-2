package parcial;

/**
 * Clase abstracta que representa un instrumento musical en la biblioteca
 */
public class Instrumento {
    protected String codigoId;
    protected String nombre;
    protected String categoria;
    protected int añoFabricacion;
    protected String estadoConservacion;
    private Luthier luthier;
    
    public Instrumento(String codigoId, String nombre, String categoria, int añoFabricacion, String estadoConservacion) {
        this.codigoId = codigoId;
        this.nombre = nombre;
        this.categoria = categoria;
        this.añoFabricacion = añoFabricacion;
        this.estadoConservacion = estadoConservacion;
    }
    
    // Getters y Setters
    public String getCodigoId() {
        return codigoId;
    }
    
    public void setCodigoId(String codigoId) {
        this.codigoId = codigoId;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getCategoria() {
        return categoria;
    }
    
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    
    public int getAñoFabricacion() {
        return añoFabricacion;
    }
    
    public void setAñoFabricacion(int añoFabricacion) {
        this.añoFabricacion = añoFabricacion;
    }
    
    public String getEstadoConservacion() {
        return estadoConservacion;
    }
    
    public void setEstadoConservacion(String estadoConservacion) {
        this.estadoConservacion = estadoConservacion;
    }
    
    public Luthier getLuthier() {
        return luthier;
    }
    
    public void setLuthier(Luthier luthier) {
        this.luthier = luthier;
    }

    public double calcularValorPrestamoDiario() {
        return 6000;
    }
    
    @Override
    public String toString() {
        return "Instrumento{" +
                "codigoId='" + codigoId + '\'' +
                ", nombre='" + nombre + '\'' +
                ", categoria='" + categoria + '\'' +
                ", añoFabricacion=" + añoFabricacion +
                ", estadoConservacion='" + estadoConservacion + '\'' +
                ", luthier=" + (luthier != null ? luthier.getNombre() : "No asignado") +
                '}';
    }
}