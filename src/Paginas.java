
public class Paginas {

    public static final String BIENVENIDA = """
        "<html>"\r
        + "<head><title>Bienvenida</title></head>"\r
        + "<body>"\r
        + "<h1>Bienvenida</h1>"\r
        + "<p>Bienvenido a la p\u00e1gina de inicio del servidor."\r
        + "</body>"\r
        + "</html>";""";
    public static final String CONTACTO = """
        "<html>"\r
        + "<head><title>Contacto</title></head>"\r
        + "<body>"\r
        + "<h1>Contacto</h1>"\r
        + "<p>Bienvenido a la p\u00e1gina de contacto"\r
        + "</body>"\r
        + "</html>";""";
    public static final String ERROR_404 = """
        "<html>"\r
        + "<head><title>noEncontrado</title></head>"\r
        + "<body>"\r
        + "<h1>\u00a1ERROR_404! P\u00e1gina no encontrada</h1>"\r
        + "<p>La p\u00e1gina que solicitaste no existe en nuestro servidor"\r
        + "</body>"\r
        + "</html>";""";

    public static String curiosidadAleatoria() {
        // Devuelve una curiosidad distinta
        return ":::Curiosidad aleatoria:::";
    }
}
