package parcial;

/**
 * Clase que representa un usuario de la biblioteca musical
 */
public class Usuario {
    private String numeroId;
    private String nombreCompleto;
    private String correoElectronico;
    private String telefono;
    private String nivelExperienciaMusical;
    
    public Usuario(String numeroId, String nombreCompleto, String correoElectronico, String telefono, String nivelExperienciaMusical) {
        this.numeroId = numeroId;
        this.nombreCompleto = nombreCompleto;
        this.correoElectronico = correoElectronico;
        this.telefono = telefono;
        this.nivelExperienciaMusical = nivelExperienciaMusical;
    }
    
    // Getters y Setters
    public String getNumeroId() {
        return numeroId;
    }
    
    public void setNumeroId(String numeroId) {
        this.numeroId = numeroId;
    }
    
    public String getNombreCompleto() {
        return nombreCompleto;
    }
    
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
    
    public String getCorreoElectronico() {
        return correoElectronico;
    }
    
    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }
    
    public String getTelefono() {
        return telefono;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    public String getNivelExperienciaMusical() {
        return nivelExperienciaMusical;
    }
    
    public void setNivelExperienciaMusical(String nivelExperienciaMusical) {
        this.nivelExperienciaMusical = nivelExperienciaMusical;
    }
    
    @Override
    public String toString() {
        return "Usuario{" +
                "numeroId='" + numeroId + '\'' +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", correoElectronico='" + correoElectronico + '\'' +
                ", telefono='" + telefono + '\'' +
                ", nivelExperienciaMusical='" + nivelExperienciaMusical + '\'' +
                '}';
    }
}