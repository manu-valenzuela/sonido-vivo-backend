package cl.duoc.usuarios.validation;

// Expresiones regulares compartidas por los DTO de usuarios.
// Son las mismas reglas que aplica el frontend en src/utils/validaciones/validacionesTexto.js
public final class ReglasTexto {

    // Solo letras (con tildes y ñ) y espacios: nombres y apellidos
    public static final String SOLO_LETRAS = "^[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]+$";

    // Letras, números, espacios y . , : = ¿ ? -  : direcciones
    public static final String LETRAS_Y_SIMBOLOS = "^[A-Za-zÁÉÍÓÚáéíóúÑñ0-9\\s.,:=¿?-]+$";

    private ReglasTexto() {
    }
}
