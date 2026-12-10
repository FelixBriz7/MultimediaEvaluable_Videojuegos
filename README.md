# Mis Videojuegos – Proyecto PMDM 26/27

La app tiene un login y, al entrar, un listado de videojuegos. En cada versión le vamos añadiendo cosas nuevas.

- **Usuario de prueba:** `admin`
- **Contraseña:** `1234`

## Material utilizado

- PDF *Proyecto a evaluar antes de la primera evaluación* y PDF *Versionados del proyecto* (qué pide cada versión).
- Apuntes **UD3_RECYC_FRAG_LISTENER**.
- Recursos del profesor **base-proyecto-crud** (https://github.com/srodenas/base-proyecto-crud).
- Mi repositorio anterior **Login_y_CardView** (login de la versión 1.0).

## Versión 1.1

En esta versión he puesto el listado de videojuegos con un RecyclerView y la opción de borrar.

Lo primero que hice fue preparar el proyecto: activé el ViewBinding y añadí las librerías de RecyclerView y Fragment en el Gradle

Luego hice la clase **Videojuego**, que es mi clase POJO. Guarda el nombre, la plataforma, el género y el año de cada juego.

Para los datos creé tres cosas:
- **Repository**, donde tengo guardada la lista de videojuegos en memoria.
- **InterfaceDao**, que es la interfaz con el método `getVideojuegos()`.
- **DaoVideojuegos**, que implementa la interfaz y es el que va al Repository a por los datos.

Después hice la tarjeta de cada videojuego con un CardView, y el **AdapterVideojuego** y el **ViewHVideojuego**, que son los que pintan cada juego en el RecyclerView. Cuando se pulsa la papelera, el ViewHolder avisa con la posición del juego.

El **Controller** es el que pide los datos al DAO, crea el adaptador y se encarga de borrar. Antes de borrar sale un diálogo (**DialogBorrarVideojuego**) preguntando si estás seguro. Si dices que sí, se quita de la lista y sale un Toast.

Todo el listado está dentro de un fragmento (**VideojuegosFragment**), que va metido en el **MainActivity**.

Por último cambié el login: ahora el botón llama a `iniciarLogin()`, que comprueba los datos con `estaLogeado()`. Si están mal sale un Toast y te quedas en el login, y si están bien te lleva al MainActivity. En el Manifest puse el **LoginActivity** como pantalla de inicio.
