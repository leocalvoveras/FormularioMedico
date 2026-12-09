package formulariomedico;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Clase Paciente: guarda los datos de un paciente del formulario médico.
 * @author Leo Calvo
 */
public class Paciente {

    // Datos del paciente
    private String nombre;
    private String dni;
    private Date fechaNacimiento;
    private String telefono;
    private String email;

    // Hábitos (radios: Sí / No)
    private String fuma;
    private String alcohol;
    private String ejercicio;

    // Enfermedades previas (checks)
    private boolean cardiopatia;
    private boolean diabetes;
    private boolean hipertension;
    private boolean asma;
    private boolean artritis;
    private boolean cancer;
    private boolean epilepsia;
    private boolean ictus;

    // Único constructor, con todos los parámetros
    public Paciente(String nombre, String dni, Date fechaNacimiento, String telefono, String email,
            String fuma, String alcohol, String ejercicio, boolean cardiopatia, boolean diabetes,
            boolean hipertension, boolean asma, boolean artritis, boolean cancer, boolean epilepsia,
            boolean ictus) {
        this.nombre = nombre;
        this.dni = dni;
        this.fechaNacimiento = fechaNacimiento;
        this.telefono = telefono;
        this.email = email;
        this.fuma = fuma;
        this.alcohol = alcohol;
        this.ejercicio = ejercicio;
        this.cardiopatia = cardiopatia;
        this.diabetes = diabetes;
        this.hipertension = hipertension;
        this.asma = asma;
        this.artritis = artritis;
        this.cancer = cancer;
        this.epilepsia = epilepsia;
        this.ictus = ictus;
    }

    // Getters y setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public Date getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(Date fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getFuma() { return fuma; }
    public void setFuma(String fuma) { this.fuma = fuma; }
    public String getAlcohol() { return alcohol; }
    public void setAlcohol(String alcohol) { this.alcohol = alcohol; }
    public String getEjercicio() { return ejercicio; }
    public void setEjercicio(String ejercicio) { this.ejercicio = ejercicio; }
    public boolean isCardiopatia() { return cardiopatia; }
    public void setCardiopatia(boolean cardiopatia) { this.cardiopatia = cardiopatia; }
    public boolean isDiabetes() { return diabetes; }
    public void setDiabetes(boolean diabetes) { this.diabetes = diabetes; }
    public boolean isHipertension() { return hipertension; }
    public void setHipertension(boolean hipertension) { this.hipertension = hipertension; }
    public boolean isAsma() { return asma; }
    public void setAsma(boolean asma) { this.asma = asma; }
    public boolean isArtritis() { return artritis; }
    public void setArtritis(boolean artritis) { this.artritis = artritis; }
    public boolean isCancer() { return cancer; }
    public void setCancer(boolean cancer) { this.cancer = cancer; }
    public boolean isEpilepsia() { return epilepsia; }
    public void setEpilepsia(boolean epilepsia) { this.epilepsia = epilepsia; }
    public boolean isIctus() { return ictus; }
    public void setIctus(boolean ictus) { this.ictus = ictus; }

    // Informe maquetado para imprimir
    @Override
    public String toString() {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        String enfermedades = "";
        if (cardiopatia) enfermedades += "Enfermedad cardíaca, ";
        if (diabetes) enfermedades += "Diabetes, ";
        if (hipertension) enfermedades += "Hipertensión, ";
        if (asma) enfermedades += "Asma, ";
        if (artritis) enfermedades += "Artritis, ";
        if (cancer) enfermedades += "Cáncer, ";
        if (epilepsia) enfermedades += "Epilepsia, ";
        if (ictus) enfermedades += "Ictus, ";

        if (enfermedades.isEmpty()) {
            enfermedades = "Ninguna indicada";
        } else {
            // quitamos la última coma y el espacio
            enfermedades = enfermedades.substring(0, enfermedades.length() - 2);
        }

        return "======= INFORME DEL PACIENTE =======\n"
                + "INFORMACIÓN DEL PACIENTE\n"
                + "  Nombre:     " + nombre + "\n"
                + "  DNI:        " + dni.toUpperCase() + "\n"
                + "  Nacimiento: " + formato.format(fechaNacimiento) + "\n"
                + "  Email:      " + email + "\n"
                + "  Teléfono:   " + telefono + "\n"
                + "HISTORIAL MÉDICO\n"
                + "  Fuma:       " + fuma + "\n"
                + "  Alcohol:    " + alcohol + "\n"
                + "  Ejercicio:  " + ejercicio + "\n"
                + "  Enfermedades:\n"
                + "    " + enfermedades + "\n"
                + "====================================\n";
    }
}
