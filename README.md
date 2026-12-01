Cómputo Móvil 2027-1
Ejercicio de programación 2
Grupo: 02
Profesor: ING. Amaury Hector Perea Matsumura
Alumno: Alan Elizalde Pérez
Flujo de la aplicación
MainActivity carga el contenedor de Navigation Component y abre FragmentoAcceso según nav_graph.xml.
Al pulsar Sign in, se validan los campos vacíos, el formato del correo y las credenciales de demostración
con mensajes de strings.xml; si el acceso es válido, avanza a la pantalla principal retirando el acceso del
historial.
En FragmentoPrincipal se recorre el enum Categoria para mostrar Creatures, Equipment, Materials,
Monsters y Treasure, enviando la clave seleccionada mediante Safe Args hacia el listado.
Después, ModeloLista recupera la categoría con SavedStateHandle y consulta Repositorio.obtenerCategoria
mediante funciones suspend para que FragmentoLista pase los datos a AdaptadorEntradas, mostrando nombres e imágenes
cargadas con Glide en el RecyclerView antes de navegar al detalle por ID con Safe Args. Allí, ModeloDetalle obtiene
la entrada y FragmentoDetalle presenta su información completa. Toda la red opera exclusivamente a través de
Repositorio con Retrofit, OkHttp, BuildConfig, ApiHyrule (enviando game=botw como
parámetro de consulta en las rutas de categoría y entrada) y Gson con @SerializedName.
Finalmente, ModeloCarga gestiona los estados de Cargando, Contenido y Error con LiveData en vista_estado_carga.xml con opción de
Retry, mientras ViewModel y SavedStateHandle mantiene el estado al rotar y mantienen el retroceso ordenado entre pantallas.
En la configuración de seguridad de red incluye explícitamente la raíz pública ISRG Root X1 para la validación TLS

También se agregó un tema claro y oscuro con el botón de sol o luna en la barra superior. La app usa la apariencia del sistema 
al abrir por primera vez y guarda la elección manual en SharedPreferences.