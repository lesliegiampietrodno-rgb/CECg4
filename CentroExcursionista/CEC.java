package CentroExcursionista;
 
import java.util.*;
import java.util.stream.Collectors;
 
public class CEC {
    private Catalogo catalogo;
    private List<Expedicionario> listaExpedicionarios;
 
    public CEC() {
        this.catalogo = new Catalogo();
        this.listaExpedicionarios = new ArrayList<>();
    }
 
    // ---- Gestión de catálogo ----
    public Catalogo getCatalogo() {
        return catalogo;
    }
 
    public void gestionarCatalogo() {
        // Aquí podrías colocar lógica de menú/operaciones del catálogo
        // Por ahora queda como punto de extensión.
    }
 
    // ---- Gestión de expedicionarios ----
    public void gestionarExpedicionario() {
        // Similar: lógica para alta/baja/modificación/listado de expedicionarios
    }
 
    public void agregarExpedicionario(Expedicionario exp) {
        if (exp != null) {
            listaExpedicionarios.add(exp);
        }
    }
 
    public boolean eliminarExpedicionarioPorId(int idExp) {
        return listaExpedicionarios.removeIf(e -> e.getIdExp() == idExp);
    }
 
    public List<Expedicionario> buscarExpedicionariosPorNombre(String nombre) {
        return listaExpedicionarios.stream()
                .filter(e -> e.getNombreExp() != null && e.getNombreExp().equalsIgnoreCase(nombre))
                .collect(Collectors.toList());
    }
 
    public List<Expedicionario> getListaExpedicionarios() {
        return Collections.unmodifiableList(listaExpedicionarios);
    }
 
    /**
     * Asigna (o crea/actualiza) un Expedicionario a una Excursión del catálogo.
     * Si existe un expedicionario con el idExp, lo actualiza; si no, lo crea y agrega.
     * Luego lo añade a la excursión indicada (si existe).
     *
     * @param nombreExp     nombre del expedicionario
     * @param idExp         identificador único
     * @param experiencia   experiencia (texto)
     * @param alergias      alergias (texto)
     * @param disponibilidad disponibilidad (true/false)
     * @param nombreExcursion nombre de la excursión donde asignar
     * @return true si se asignó a la excursión; false si no se encontró la excursión
     */
    public boolean asignarExpedicionarioAExcursion(String nombreExp,
                                                    int idExp,
                                                    String experiencia,
                                                    String alergias,
                                                    boolean disponibilidad,
                                                    String nombreExcursion) {
 
        // Buscar o crear/actualizar el expedicionario
        Expedicionario exp = listaExpedicionarios.stream()
                .filter(e -> e.getIdExp() == idExp)
                .findFirst()
                .orElse(null);
 
        if (exp == null) {
            exp = new Expedicionario(nombreExp, idExp, experiencia, alergias, disponibilidad);
            listaExpedicionarios.add(exp);
        } else {
            exp.setNombreExp(nombreExp);
            exp.setExperiencia(experiencia);
            exp.setAlergias(alergias);
            exp.setDisponible(disponibilidad);
        }
 
        // Buscar la excursión en el catálogo
        Excursion exc = catalogo.consultaExcursion(nombreExcursion);
        if (exc != null) {
            exc.agregarExpedicionario(exp);
            return true;
        }
        return false;
       }
    }