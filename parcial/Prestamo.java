package parcial;

import java.time.LocalDate;

/**
 * Clase que representa un préstamo de instrumento en la biblioteca
 */
public class Prestamo {
    private String numeroPrestamo;
    private LocalDate fechaInicio;
    private LocalDate fechaDevolucionProgramada;
    private Usuario usuario;
    private Instrumento instrumento;
    
    public Prestamo(String numeroPrestamo, LocalDate fechaInicio, LocalDate fechaDevolucionProgramada, 
                   Usuario usuario, Instrumento instrumento) {
        this.numeroPrestamo = numeroPrestamo;
        this.fechaInicio = fechaInicio;
        this.fechaDevolucionProgramada = fechaDevolucionProgramada;
        this.usuario = usuario;
        this.instrumento = instrumento;
    }
    
    public String getNumeroPrestamo() {
        return numeroPrestamo;
    }
    
    public void setNumeroPrestamo(String numeroPrestamo) {
        this.numeroPrestamo = numeroPrestamo;
    }
    
    public LocalDate getFechaInicio() {
        return fechaInicio;
    }
    
    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }
    
    public LocalDate getFechaDevolucionProgramada() {
        return fechaDevolucionProgramada;
    }
    
    public void setFechaDevolucionProgramada(LocalDate fechaDevolucionProgramada) {
        this.fechaDevolucionProgramada = fechaDevolucionProgramada;
    }
    
    public Usuario getUsuario() {
        return usuario;
    }
    
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    
    public Instrumento getInstrumento() {
        return instrumento;
    }
    
    public void setInstrumento(Instrumento instrumento) {
        this.instrumento = instrumento;
    }
    
    /**
     * Calcula el costo total del préstamo según los días y el valor diario del instrumento
     */
    public double calcularCostoTotal() {
        long dias = java.time.Duration.between(fechaInicio.atStartOfDay(), fechaDevolucionProgramada.atStartOfDay()).toDays();
        return dias * instrumento.calcularValorPrestamoDiario();
    }
    
    @Override
    public String toString() {
        return "Prestamo{" +
                "numeroPrestamo='" + numeroPrestamo + '\'' +
                ", fechaInicio=" + fechaInicio +
                ", fechaDevolucionProgramada=" + fechaDevolucionProgramada +
                ", usuario=" + (usuario != null ? usuario.getNombreCompleto() : "No asignado") +
                ", instrumento=" + (instrumento != null ? instrumento.getNombre() : "No asignado") +
                ", costoTotal=" + calcularCostoTotal() +
                '}';
    }
}