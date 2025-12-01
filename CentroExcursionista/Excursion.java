package CentroExcursionista;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
 
public class Excursion {
    private String lugar;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private int duracion;          
    private String dificultad;
    private List<Expedicionario> expedicionarios; 
 
    public Excursion(String lugar,
                     LocalDate fechaInicio,
                     LocalDate fechaFin,
                     int duracion,
                     String dificultad) {
        this.lugar = lugar;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.duracion = duracion;
        this.dificultad = dificultad;
        this.expedicionarios = new ArrayList<>();
    }
 
    public String getLugar() { return lugar; }
    public void setLugar(String lugar) { this.lugar = lugar; }
 
    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }
 
    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }
 
    public int getDuracion() { return duracion; }
    public void setDuracion(int duracion) { this.duracion = duracion; }
 
    public String getDificultad() { return dificultad; }
    public void setDificultad(String dificultad) { this.dificultad = dificultad; }
 
    public List<Expedicionario> getExpedicionarios() {
        return Collections.unmodifiableList(expedicionarios);
    }
 
    public void agregarExpedicionario(Expedicionario e) {
        if (e != null) {
            expedicionarios.add(e);
        }
    }
 
    public boolean quitarExpedicionarioPorId(int idExp) {
        return expedicionarios.removeIf(e -> e.getIdExp() == idExp);
       }
    }