package parcial;

/**
 * Clase que representa un instrumento de viento con características específicas
 */
public class InstrumentoViento extends Instrumento {
    private String tipoBoquilla;
    private String materialCuerpo;
    
    public InstrumentoViento(String codigoId, String nombre, String categoria, 
                           int añoFabricacion, String estadoConservacion,
                           String tipoBoquilla, String materialCuerpo) {
        super(codigoId, nombre, categoria, añoFabricacion, estadoConservacion);
        this.tipoBoquilla = tipoBoquilla;
        this.materialCuerpo = materialCuerpo;
    }
    
    /**
     * Calcula el valor de préstamo diario para instrumentos de viento
     * Fórmula: 
     * - Metal: $7000
     * - Madera: $4000
     */
    public double calcularValorPrestamoDiario() {
        if (materialCuerpo.toLowerCase().contains("metal")) {
            return 7000.0;
        } else if (materialCuerpo.toLowerCase().contains("madera")) {
            return 4000.0;
        } else {
            return 4000.0; // Por defecto si no es metal
        }
    }
    
    public String getTipoBoquilla() {
        return tipoBoquilla;
    }
    
    public void setTipoBoquilla(String tipoBoquilla) {
        this.tipoBoquilla = tipoBoquilla;
    }
    
    public String getMaterialCuerpo() {
        return materialCuerpo;
    }
    
    public void setMaterialCuerpo(String materialCuerpo) {
        this.materialCuerpo = materialCuerpo;
    }
    
    @Override
    public String toString() {
        return "InstrumentoViento{" +
                "codigoId='" + getCodigoId() + '\'' +
                ", nombre='" + getNombre() + '\'' +
                ", categoria='" + getCategoria() + '\'' +
                ", añoFabricacion=" + getAñoFabricacion() +
                ", estadoConservacion='" + getEstadoConservacion() + '\'' +
                ", tipoBoquilla='" + tipoBoquilla + '\'' +
                ", materialCuerpo='" + materialCuerpo + '\'' +
                ", luthier=" + (getLuthier() != null ? getLuthier().getNombre() : "No asignado") +
                '}';
    }
}