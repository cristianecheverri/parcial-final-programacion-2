package parcial;

/**
 * Clase que representa un instrumento de cuerda con características específicas
 */
public class InstrumentoCuerda extends Instrumento {
    private int numeroCuerdas;
    private String tipoAfinacion;
    
    public InstrumentoCuerda(String codigoId, String nombre, String categoria, 
                           int añoFabricacion, String estadoConservacion,
                           int numeroCuerdas, String tipoAfinacion) {
        super(codigoId, nombre, categoria, añoFabricacion, estadoConservacion);
        this.numeroCuerdas = numeroCuerdas;
        this.tipoAfinacion = tipoAfinacion;
    }
    
    /**
     * Calcula el valor de préstamo diario para instrumentos de cuerda
     * Fórmula: $5000 + ($500 × número de cuerdas)
     */
    public double calcularValorPrestamoDiario() {
        return 5000.0 + (500.0 * numeroCuerdas);
    }
    
    public int getNumeroCuerdas() {
        return numeroCuerdas;
    }
    
    public void setNumeroCuerdas(int numeroCuerdas) {
        this.numeroCuerdas = numeroCuerdas;
    }
    
    public String getTipoAfinacion() {
        return tipoAfinacion;
    }
    
    public void setTipoAfinacion(String tipoAfinacion) {
        this.tipoAfinacion = tipoAfinacion;
    }
    
    @Override
    public String toString() {
        return "InstrumentoCuerda{" +
                "codigoId='" + getCodigoId() + '\'' +
                ", nombre='" + getNombre() + '\'' +
                ", categoria='" + getCategoria() + '\'' +
                ", añoFabricacion=" + getAñoFabricacion() +
                ", estadoConservacion='" + getEstadoConservacion() + '\'' +
                ", numeroCuerdas=" + numeroCuerdas +
                ", tipoAfinacion='" + tipoAfinacion + '\'' +
                ", luthier=" + (getLuthier() != null ? getLuthier().getNombre() : "No asignado") +
                '}';
    }
}