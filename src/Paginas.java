
public class Paginas {

    public static final String BIENVENIDA
            = "<html>"
            + "<head><title>Bienvenida</title></head>"
            + "<body>"
            + "<h1>Bienvenida</h1>"
            + "<p>Bienvenido a la p\u00e1gina de inicio del servidor.</p>"
            + "</body>"
            + "</html>";
    public static final String CONTACTO
            = "<html>"
            + "<head><title>Contacto</title></head>"
            + "<body>"
            + "<h1>Contacto</h1>"
            + "<p>Bienvenido a la p\u00e1gina de contacto</p>"
            + "</body>"
            + "</html>";
    public static final String ERROR_404
            = "<html>"
            + "<head><title>P\u00e1gin no encontrada</title></head>"
            + "<body>"
            + "<h1>\u00a1ERROR_404! P\u00e1gina no encontrada</h1>"
            + "<p>La p\u00e1gina que solicitaste no existe en nuestro servidor</p>"
            + "</body>"
            + "</html>";

    public static String curiosidadAleatoria() {
        // Devuelve una curiosidad distinta
        return "\n:::Curiosidad aleatoria:::";
    }
}
