package CentroExcursionista;

 
public class Montaña {
    private String nombre;
    private int altura;   
    private String ubicacion;
    private String dificultad;
 
    public Montaña(String nombre, int altura, String ubicacion, String dificultad) {
        this.nombre = nombre;
        this.altura = altura;
        this.ubicacion = ubicacion;
        this.dificultad = dificultad;
    }
 
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
 
    public int getAltura() { return altura; }
    public void setAltura(int altura) { this.altura = altura; }
 
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
 
    public String getDificultad() { return dificultad; }
    public void setDificultad(String dificultad) { this.dificultad = dificultad; }
}
