package CentroExcursionista;

import java.util.*;
 
public class Catalogo {
    private List<Montaña> montanas;
    private List<Excursion> excursiones;
 
    public Catalogo() {
        this.montanas = new ArrayList<>();
        this.excursiones = new ArrayList<>();
    }
 
    // ----- Montañas -----
    public void crearMontana(Montaña m) {
        if (m != null) montanas.add(m);
    }
 
    public Montaña consultaMontana(String nombre) {
        for (Montaña m : montanas) {
            if (m.getNombre() != null && m.getNombre().equalsIgnoreCase(nombre)) {
                return m;
            }
        }
        return null;
    }
 
    public boolean editarMontana(String nombre, Montaña nueva) {
        for (int i = 0; i < montanas.size(); i++) {
            if (montanas.get(i).getNombre().equalsIgnoreCase(nombre)) {
                montanas.set(i, nueva);
                return true;
            }
        }
        return false;
    }
 
    public boolean borrarMontana(String nombre) {
        return montanas.removeIf(m -> m.getNombre() != null && m.getNombre().equalsIgnoreCase(nombre));
    }
 
    public List<Montaña> getMontanas() {
        return Collections.unmodifiableList(montanas);
    }
 
    // ----- Excursiones -----
    public void crearExcursion(Excursion e) {
        if (e != null) excursiones.add(e);
    }
 
    public Excursion consultaExcursion(String lugar) {
        for (Excursion e : excursiones) {
            if (e.getLugar() != null && e.getLugar().equalsIgnoreCase(lugar)) {
                return e;
            }
        }
        return null;
    }
 
    public boolean editarExcursion(String lugar, Excursion nueva) {
        for (int i = 0; i < excursiones.size(); i++) {
            if (excursiones.get(i).getLugar().equalsIgnoreCase(lugar)) {
                excursiones.set(i, nueva);
                return true;
            }
        }
        return false;
    }
 
    public boolean borrarExcursion(String lugar) {
        return excursiones.removeIf(e -> e.getLugar() != null && e.getLugar().equalsIgnoreCase(lugar));
    }
 
    public List<Excursion> getExcursiones() {
        return Collections.unmodifiableList(excursiones);
    }
}