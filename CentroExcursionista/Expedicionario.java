package CentroExcursionista;
 
public class Expedicionario {
    private String nombreExp;
    private int idExp;
    private String experiencia;
    private String alergias;
    private boolean disponible;
 
    public Expedicionario(String nombreExp, int idExp, String experiencia, String alergias, boolean disponible) {
        this.nombreExp = nombreExp;
        this.idExp = idExp;
        this.experiencia = experiencia;
        this.alergias = alergias;
        this.disponible = disponible;
    }
 
    public String getNombreExp() { return nombreExp; }
    public void setNombreExp(String nombreExp) { this.nombreExp = nombreExp; }
 
    public int getIdExp() { return idExp; }
    public void setIdExp(int idExp) { this.idExp = idExp; }
 
    public String getExperiencia() { return experiencia; }
    public void setExperiencia(String experiencia) { this.experiencia = experiencia; }
 
    public String getAlergias() { return alergias; }
    public void setAlergias(String alergias) { this.alergias = alergias; }
 
    public boolean estaDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}