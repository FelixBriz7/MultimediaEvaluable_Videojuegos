# Mis Videojuegos – Proyecto PMDM 26/27

La app tiene un login y, al entrar, un listado de videojuegos. En cada versión le vamos añadiendo cosas nuevas.

- **Usuario de prueba:** `admin`
- **Contraseña:** `1234`

## Material utilizado

- PDF *Proyecto a evaluar antes de la primera evaluación* y PDF *Versionados del proyecto* (qué pide cada versión).
- Apuntes **UD3_RECYC_FRAG_LISTENER**.
- Recursos del profesor **base-proyecto-crud** (https://github.com/srodenas/base-proyecto-crud).
- Mi repositorio anterior **Login_y_CardView** (login de la versión 1.0).

## Versión 1.2

En esta versión he completado el CRUD (alta, edición y borrado), he añadido un segundo listado de plataformas, el registro en el login y la navegación con Navigation component.

Primero preparé los datos para poder modificarlos. La lista del **Repository** ahora es una `MutableList`, y en **InterfaceDao** añadí los métodos `addVideojuego()`, `updateVideojuego()` y `deleteVideojuego()`, que **DaoVideojuegos** implementa. El Controller ya no toca la lista directamente: todo lo hace a través del DAO.

Para mostrarla usé la librería **Glide**, que descarga la imagen desde el enlace con un tiempo máximo de espera de 2,5 segundos (`timeout()`). Añadí el permiso de Internet en el Manifest y, mientras carga o si falla, se ve el icono del mando.

En cada tarjeta añadí un botón de editar (el lápiz) al lado de la papelera. Para crear y editar hice un solo diálogo, **DialogVideojuego**: si le paso `null` sale vacío para crear un juego nuevo, y si le paso un videojuego sale con sus datos para editarlo. Antes de guardar comprueba que estén rellenos el nombre, la plataforma, el género y el año. Para crear añadí un botón "+" (FloatingActionButton) en el fragmento de videojuegos. Después de cada cambio, el Controller avisa al adaptador solo de la tarjeta que ha cambiado (`notifyItemInserted`, `notifyItemChanged` y `notifyItemRemoved`).

Luego hice el listado horizontal de plataformas. Creé la clase **Plataforma** (nombre y fabricante), su lista en el Repository, **InterfaceDaoPlataformas** y **DaoPlataformas**. Este listado tiene su propia tarjeta, su adaptador (**AdapterPlataforma** y **ViewHPlataforma**) y su fragmento (**PlataformasFragment**), con un `LinearLayoutManager` en horizontal. Como solo sirve para consultar, no tiene botones.

En el **MainActivity** puse los dos listados, cada uno en su FragmentContainerView, dentro de un LinearLayout vertical. Con `layout_weight` reparto el alto: plataformas arriba con peso 1 (el 20%) y videojuegos abajo con peso 4 (el 80%).

En el login añadí el botón "¿No tienes cuenta? Regístrate", que abre **DialogRegistro**. Pide usuario, email y contraseña, pero de momento no guarda nada: solo informa con un Toast. El registro de verdad llegará con Firebase en la versión 1.3.

Por último añadí **Navigation component**. En el Gradle puse las librerías de Navigation y el plugin **Safe Args**. Creé el `nav_graph` con dos destinos: el listado de videojuegos, que es la pantalla de inicio, y la nueva pantalla **DetalleVideojuegoFragment**, que recibe como argumento la posición del juego. En el MainActivity, el contenedor de videojuegos pasó a ser un **NavHostFragment** que carga ese grafo. Al pulsar una tarjeta, el Controller navega al detalle con `VideojuegosFragmentDirections`, y el detalle recoge la posición con `navArgs()`. El detalle muestra la portada y los datos del juego, y con el botón Volver (o el botón atrás del móvil) se vuelve al listado con `navigateUp()`.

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
