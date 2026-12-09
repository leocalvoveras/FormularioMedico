package formulariomedico;

import java.util.Date;
import java.util.Enumeration;
import javax.swing.AbstractButton;
import javax.swing.ButtonGroup;

/**
 * Clase Utilidades: métodos para validar los campos del formulario.
 * @author Leo Calvo
 */
public class Utilidades {

    // Campo de texto vacío (o solo espacios)
    public static boolean campoVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }

    // Solo letras (con tildes, ñ y espacios)
    public static boolean soloLetras(String texto) {
        return texto.matches("[A-Za-zÁÉÍÓÚÜÑáéíóúüñ ]+");
    }

    // DNI: 8 números y una letra
    public static boolean validarDni(String dni) {
        return dni.matches("[0-9]{8}[A-Za-z]");
    }

    // Teléfono: 9 números
    public static boolean validarTelefono(String telefono) {
        return telefono.matches("[0-9]{9}");
    }

    // Email sencillo: texto@texto.texto
    public static boolean validarEmail(String email) {
        return email.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
    }

    // La fecha de nacimiento no puede ser posterior a hoy
    public static boolean validarFechaNacimiento(Date fecha) {
        return fecha != null && !fecha.after(new Date());
    }

    // Comprueba que hay un radio seleccionado dentro del grupo
    public static boolean radioSeleccionado(ButtonGroup grupo) {
        return grupo.getSelection() != null;
    }

    // Devuelve el texto del radio seleccionado del grupo
    public static String textoSeleccionado(ButtonGroup grupo) {
        Enumeration<AbstractButton> botones = grupo.getElements();
        while (botones.hasMoreElements()) {
            AbstractButton boton = botones.nextElement();
            if (boton.isSelected()) {
                return boton.getText();
            }
        }
        return "";
    }
}
