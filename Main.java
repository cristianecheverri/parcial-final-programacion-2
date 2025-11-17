import java.time.LocalDate; // Importar todas las clases del paquete parcial
import parcial.*;

/**
 * Clase principal que demuestra el funcionamiento del sistema de biblioteca musical
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE BIBLIOTECA MUSICAL \"MELODÍAS DEL ALMA\" ===\n");
        
        // Crear luthiers
        Luthier luthier1 = new Luthier("Carlos Pérez", "Instrumentos de cuerda", 15, "3001234567");
        Luthier luthier2 = new Luthier("María González", "Instrumentos de viento", 12, "3007654321");
        
        System.out.println("1. LUTHIERS CREADOS:");
        System.out.println("   " + luthier1);
        System.out.println("   " + luthier2);
        System.out.println();
        
        // Crear usuarios
        Usuario usuario1 = new Usuario("12345678", "Juan Pérez", "juan.perez@email.com", "3011111111", "intermedio");
        Usuario usuario2 = new Usuario("87654321", "Ana Martínez", "ana.martinez@email.com", "3022222222", "avanzado");
        
        System.out.println("2. USUARIOS REGISTRADOS:");
        System.out.println("   " + usuario1);
        System.out.println("   " + usuario2);
        System.out.println();
        
        // Crear instrumentos de cuerda
        InstrumentoCuerda violin = new InstrumentoCuerda("V001", "Violín Stradivarius", "cuerda", 2020, "excelente", 4, "AFINACION_CUERDAS");
        violin.setLuthier(luthier1);
        
        InstrumentoCuerda guitarra = new InstrumentoCuerda("V002", "Guitarra Classical", "cuerda", 2018, "bueno", 6, "AFINACION_CUERDAS");
        guitarra.setLuthier(luthier1);
        
        System.out.println("3. INSTRUMENTOS DE CUERDA:");
        System.out.println("   " + violin);
        System.out.println("   Valor diario: $" + violin.calcularValorPrestamoDiario());
        System.out.println();
        System.out.println("   " + guitarra);
        System.out.println("   Valor diario: $" + guitarra.calcularValorPrestamoDiario());
        System.out.println();
        
        // Crear instrumentos de viento
        InstrumentoViento clarinete = new InstrumentoViento("V003", "Clarinete Yamaha", "viento", 2019, "excelente", "boquilla_simple", "madera");
        clarinete.setLuthier(luthier2);
        
        InstrumentoViento trompeta = new InstrumentoViento("V004", "Trompeta Bach", "viento", 2021, "bueno", "boquilla_profesional", "metal");
        trompeta.setLuthier(luthier2);
        
        System.out.println("4. INSTRUMENTOS DE VIENTO:");
        System.out.println("   " + clarinete);
        System.out.println("   Valor diario: $" + clarinete.calcularValorPrestamoDiario());
        System.out.println();
        System.out.println("   " + trompeta);
        System.out.println("   Valor diario: $" + trompeta.calcularValorPrestamoDiario());
        System.out.println();
        
        // Crear préstamos
        LocalDate fechaActual = LocalDate.now();
        LocalDate fechaFutura1 = fechaActual.plusDays(7);
        LocalDate fechaFutura2 = fechaActual.plusDays(3);
        
        Prestamo prestamo1 = new Prestamo("P001", fechaActual, fechaFutura1, usuario1, violin);
        Prestamo prestamo2 = new Prestamo("P002", fechaActual, fechaFutura2, usuario2, trompeta);
        
        System.out.println("5. PRÉSTAMOS REALIZADOS:");
        System.out.println("   " + prestamo1);
        System.out.println();
        System.out.println("   " + prestamo2);
        System.out.println();
        
        // Demostrar polimorfismo
        System.out.println("6. DEMOSTRACIÓN DE POLIMORFISMO:");
        Instrumento[] instrumentos = {violin, guitarra, clarinete, trompeta};
        
        for (int i = 0; i < instrumentos.length; i++) {
            System.out.println("   Instrumento " + (i+1) + ": " + instrumentos[i].getNombre());
            System.out.println("   Tipo: " + instrumentos[i].getClass().getSimpleName());
            System.out.println("   Valor diario: $" + instrumentos[i].calcularValorPrestamoDiario());
            System.out.println();
        }
        
        // Resumen del sistema
        System.out.println("7. RESUMEN DEL SISTEMA:");
        System.out.println("   Total de luthiers: " + 2);
        System.out.println("   Total de usuarios: " + 2);
        System.out.println("   Total de instrumentos: " + 4);
        System.out.println("   Total de préstamos activos: " + 2);
        System.out.println("   Ingresos proyectados: $" + (prestamo1.calcularCostoTotal() + prestamo2.calcularCostoTotal()));
        
        System.out.println("\n=== DEMOSTRACIÓN COMPLETADA ===");
    }
}