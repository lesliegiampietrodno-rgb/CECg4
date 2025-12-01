package CentroExcursionista;

public class Alpinista extends Expedicionario {
    private String rango;
    private boolean cima; // ¿Logro llegar a la cima?
 
    public Alpinista(String nombreExp, int idExp, String experiencia, String alergias,
                     boolean disponible, String rango, boolean cima) {
        super(nombreExp, idExp, experiencia, alergias, disponible);
        this.rango = rango;
        this.cima = cima;
    }
 
    public String getRango() { return rango; }
    public void setRango(String rango) { this.rango = rango; }
 
    public boolean esCima() { return cima; }
    public void setCima(boolean cima) { this.cima = cima; }
}
 