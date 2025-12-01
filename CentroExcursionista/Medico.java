package CentroExcursionista;
 
public class Medico extends Expedicionario {
    private String idColegiado;
    private String especialista;
 
    public Medico(String nombreExp, int idExp, String experiencia, String alergias,
                  boolean disponible, String idColegiado, String especialista) {
        super(nombreExp, idExp, experiencia, alergias, disponible);
        this.idColegiado = idColegiado;
        this.especialista = especialista;
    }
 
    public String getIdColegiado() { return idColegiado; }
    public void setIdColegiado(String idColegiado) { this.idColegiado = idColegiado; }
 
    public String getEspecialista() { return especialista; }
    public void setEspecialista(String especialista) { this.especialista = especialista; }
}