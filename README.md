En esta tarea la clase Servidor es la que se encarga de gestionar todo. Primero abre la comunicación para esperar la conexión de los clientes. Cuando un cliente se conecta, se procede al lanzamiento de un thread para gestionar la petición del cliente. 

Cada thread generado procesa la petición del cliente. Primero abre los flujos de entrada y salida, y según los datos de entrada proporcionados por el cliente, genera una respuesta y devuelve la página acorde a la solicitud. Si no se pide ninguna página concreta, muestra la bienvenida por defecto. Si se solicita la página “contacto” o la página “curiosidad”, devuelve el contenido acorde. En caso de que la solicitud no coincida con ninguna de las opciones, devolverá una notificación de “error”, clarificando que la página solicitada no existe.

Tras procesar la petición del cliente, el propio thread cierra la conexión del socket del cliente.

En este caso el servidor siempre está esperando entradas de cliente con un bucle while(true), simulando un servidor que está siempre encendido. 

