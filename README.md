📝 Proyecto: Lista de Tareas (To-Do List)

¡Hola! 👋 Bienvenidos y bienvenidas a este proyecto.

Este es un programa hecho en Java para guardar tareas en una base de datos. Para que este código funcione en tu propio ordenador, tienes que seguir estos pasos con mucho cuidado. ¡Vamos a ello!
🛠️ 1. Lo que necesitas tener abierto

Antes de empezar, asegúrate de tener encendido:

    Tu editor de código abierto (en este caso, IntelliJ).

    Tu servidor de base de datos encendido (en este caso, MySQL Workbench]).

🗄️ 2. Prepara la Base de Datos

El programa necesita un lugar donde guardar la información.

    Abre tu programa de base de datos.

    Crea una base de datos nueva que se llame exactamente todolist.

🔐 3. Configura tus contraseñas (Paso muy importante)

El código necesita saber tu usuario y tu contraseña de MySQL para poder entrar. Por seguridad, esto lo guardamos en un archivo secreto.

Haz exactamente esto:

    En la carpeta principal del proyecto, busca un archivo llamado .envAlumnos.

    Haz una copia de ese archivo.

    A la copia, cámbiale el nombre. Tienes que llamarlo exactamente .env (con un punto al principio y nada más).

    Abre tu nuevo archivo .env.

    Cambia las palabras por tus datos reales.

✅ CÓMO SE HACE BIEN:
Fragmento de código

DB_URL=jdbc:mysql://localhost:3306/todolist
DB_USER=root
DB_PASSWORD=1234

(Escribe todo junto, sin espacios al lado del signo = y sin comillas).

❌ CÓMO SE HACE MAL (Dará error):

DB_USER = "root"
DB_PASSWORD = 1234;

(No dejes espacios en blanco, no uses comillas " y no pongas punto y coma ; al final).

▶️ 4. ¡A jugar!

Si has hecho los pasos anteriores:

    Ve a tu editor de código.

    Abre el archivo principal llamado Main.java.

    Pulsa el botón verde de Run (o Play) ▶️.

    En la consola de abajo deberías ver el mensaje: "Conexión a la DDBB exitosa :)".

    ¡Ya puedes empezar a escribir y guardar tus tareas!