# Buscaminas en Java

Este proyecto es un juego de Buscaminas que se usa desde la consola. Tiene un tablero de 10 filas, 10 columnas y 10 minas. El jugador escribe una coordenada para abrir una casilla o poner una bandera.

El proyecto está preparado para abrirse en Eclipse. El código del juego y sus pruebas no necesita librerías externas, Maven ni Gradle. Su configuración usa el nivel de Java 17.

## Contenido

1. [Qué se necesita e instalación](#1-qué-se-necesita-e-instalación)
2. [Descargar y abrir en Eclipse](#2-descargar-y-abrir-en-eclipse)
3. [Ejecutar y jugar](#3-ejecutar-y-jugar)
4. [Carpetas y archivos](#4-carpetas-y-archivos)
5. [Arquitectura del código](#5-arquitectura-del-código)
6. [Palabras básicas del código](#6-palabras-básicas-del-código)
7. [Clases, constructores y métodos](#7-clases-constructores-y-métodos)
8. [Excepciones y errores](#8-excepciones-y-errores)
9. [Cómo funciona la recursividad](#9-cómo-funciona-la-recursividad)
10. [Pruebas del proyecto](#10-pruebas-del-proyecto)
11. [Compilar desde PowerShell](#11-compilar-desde-powershell)
12. [Problemas comunes](#12-problemas-comunes)

## 1. Qué se necesita e instalación

Los pasos de instalación de esta guía son para Windows.

Se necesita un JDK de Java 17 o posterior y Eclipse con las herramientas de Java. El JDK permite compilar y ejecutar el código. Eclipse es el programa donde se abre y revisa el proyecto.

### 1.1. Instalar Java

1. Entra a la página oficial de [Eclipse Temurin JDK](https://adoptium.net/temurin/releases/?version=17).
2. Elige la versión 17, el sistema Windows y el tipo de paquete **JDK**.
3. Elige la arquitectura de tu equipo. En un equipo Windows con procesador Intel o AMD de 64 bits se usa **x64**.
4. Descarga el instalador `.msi` y ábrelo.
5. Sigue los pasos del instalador. Mantén activada la opción para agregar Java al **PATH**. También puedes activar la opción de **JAVA_HOME**.
6. Termina la instalación.
7. Abre una ventana nueva de PowerShell y ejecuta:

```powershell
java -version
javac -version
```

Ambos comandos deben mostrar la versión instalada, que debe ser 17 o posterior. Si uno muestra Java 8, hay otra instalación de Java antes en el PATH. Para usar Eclipse también se puede elegir el JDK desde sus preferencias, como se indica más abajo.

La guía oficial del instalador está en [Instalación de Temurin en Windows](https://adoptium.net/installation/windows/).

### 1.2. Instalar Eclipse

1. Entra a [Descargas oficiales de Eclipse](https://www.eclipse.org/downloads/packages/).
2. Descarga el instalador para tu sistema.
3. Abre el instalador y elige **Eclipse IDE for Java Developers**.
4. Elige la carpeta de instalación y pulsa **Install**.
5. Cuando termine, pulsa **Launch** para abrir Eclipse.
6. Eclipse pedirá un **workspace**. Es una carpeta donde guarda la lista de proyectos y los ajustes de trabajo. Puedes elegir una carpeta como `Documentos\workspace-java`.
7. Pulsa **Launch**.

Eclipse puede incluir su propio Java para arrancar. El Java que usa Eclipse para abrirse y el Java elegido para compilar este proyecto pueden ser distintos. Conserva el Java incluido por Eclipse si el instalador lo ofrece.

### 1.3. Registrar el JDK en Eclipse si hace falta

Si Eclipse ya reconoce Java 17 o posterior, se puede pasar al punto 2.

1. Abre **Window > Preferences > Java > Installed JREs**.
2. Pulsa **Add > Standard VM > Next**.
3. En **JRE home**, elige la carpeta donde quedó instalado el JDK. Elige la carpeta principal del JDK, no su carpeta `bin`.
4. Pulsa **Finish**.
5. Marca el JDK agregado y pulsa **Apply and Close**.

Aunque el menú se llama **Installed JREs**, aquí también se registra un JDK.

## 2. Descargar y abrir en Eclipse

### 2.1. Descargar desde GitHub

1. Abre el repositorio del proyecto en GitHub.
2. Pulsa el botón **Code**.
3. Elige **Download ZIP**.
4. Descomprime el ZIP en una carpeta de tu equipo.
5. Busca la carpeta que contiene `src`, `tests`, `.project` y `.classpath`. Esa es la carpeta principal del proyecto.

El nombre de la carpeta descargada puede terminar en `-master` o `-main`. Eso no cambia el nombre del proyecto dentro de Eclipse.

### 2.2. Importar el proyecto

1. Abre Eclipse y entra al workspace que vas a usar.
2. Ve a **File > Import**.
3. Elige **General > Existing Projects into Workspace** y pulsa **Next**.
4. Marca **Select root directory** y pulsa **Browse**.
5. Selecciona la carpeta que contiene `.project`.
6. En la lista debe aparecer **UPS.POO.Buscaminas**. Déjalo marcado.
7. Puedes dejar desmarcado **Copy projects into workspace** para trabajar en la carpeta descomprimida.
8. Pulsa **Finish** y espera a que termine la compilación.

El proyecto ya incluye su configuración. No hace falta pasar por **New Java Project** ni crear los paquetes otra vez. Estos pasos siguen la [guía oficial para importar proyectos existentes](https://help.eclipse.org/latest/topic/org.eclipse.platform.doc.user/tasks/tasks-importproject.htm).

También se puede importar el ZIP directamente. En el mismo asistente, usa **Select archive file**, elige el ZIP y pulsa **Finish** después de marcar el proyecto.

Para abrirlo otro día, basta con entrar al mismo workspace y buscarlo en **Project Explorer**. Si está cerrado, pulsa con el botón derecho sobre su nombre y elige **Open Project**.

### 2.3. Comprobar Java del proyecto

La configuración indica **JavaSE-17**. Esto permite compilar el juego con nivel 17, aunque se use un JDK posterior.

Si aparece un error de Java, abre las propiedades del proyecto con el botón derecho:

1. En **Properties > Java Build Path > Libraries**, revisa **JRE System Library**.
2. Si está sin resolver, usa **Edit** y elige **Execution environment: JavaSE-17**.
3. En **Window > Preferences > Java > Installed JREs > Execution Environments**, selecciona **JavaSE-17** y asígnale un JDK compatible que tengas instalado.
4. En **Properties > Java Compiler**, comprueba que el nivel del proyecto sea **17**.
5. En **Project**, deja activado **Build Automatically**.

No se necesita Java 26 para el código de este proyecto. Java 17 alcanza para las instrucciones y funciones que usa.

## 3. Ejecutar y jugar

### 3.1. Ejecutar desde Eclipse

1. Dentro de `src`, abre el paquete `ups.poo.buscaminas.aplicacion`.
2. Busca `AplicacionBuscaminas.java`.
3. Pulsa con el botón derecho sobre el archivo.
4. Elige **Run As > Java Application**.
5. Haz clic dentro de **Console**, escribe una jugada y pulsa Enter.

La clase principal completa es `ups.poo.buscaminas.aplicacion.AplicacionBuscaminas`. Su método `main` inicia el juego.

### 3.2. Comandos

| Lo que se escribe | Qué hace |
| --- | --- |
| `A5` | Abre la casilla de la fila A y la columna 5. |
| `a5` | Hace lo mismo que `A5`. Se aceptan minúsculas. |
| `A 5` | También abre A5. Se permiten espacios entre la letra y el número. |
| `F A5` | Coloca una bandera en A5. Si ya tiene bandera, la quita. |
| `F7` | Abre la casilla F7. La letra F aquí es la fila. |
| `F F7` | Coloca o quita una bandera en F7. |
| `0` | Sale del juego sin sumar una derrota. |

Las filas van de **A a J** y las columnas de **1 a 10**. Para poner una bandera debe haber un espacio después de la primera `F`.

### 3.3. Símbolos del tablero

| Símbolo | Qué significa |
| --- | --- |
| `#` | Casilla que sigue oculta. |
| `F` | Casilla con bandera. |
| `.` | Casilla abierta sin minas alrededor. |
| `1` a `8` | Cantidad de minas en las casillas vecinas. |
| `*` | Mina visible al terminar la partida. |

### 3.4. Reglas

- Se gana al descubrir todas las casillas seguras. En la partida normal hay 90.
- Se pierde al abrir una mina. La primera jugada también puede caer en una mina.
- La bandera sirve para señalar una posible mina. No confirma que exista una mina ahí.
- Para abrir una casilla marcada, primero hay que quitarle la bandera.
- Poner banderas en todas las minas no basta para ganar: deben abrirse todas las casillas seguras.
- Abrir una casilla o colocar o quitar una bandera cuenta como una jugada válida.
- Un comando inválido no aumenta las jugadas.
- La apertura automática de varias casillas cuenta dentro de la misma jugada.
- Al ganar o perder, se muestran todas las minas y se pregunta si se quiere otra partida.
- En esa pregunta, `s` empieza otra partida; `n` o Enter termina. Otra respuesta repite la pregunta.

El jugador se llama `Jugador`. No se pide un nombre al iniciar. Las victorias y derrotas se guardan mientras el programa está abierto. Al cerrarlo se pierden esos datos. No hay un archivo de partidas guardadas.

## 4. Carpetas y archivos

```text
UPS.POO.Buscaminas/
├── .project
├── .classpath
├── .gitignore
├── .settings/
│   ├── org.eclipse.jdt.core.prefs
│   └── org.eclipse.core.resources.prefs
├── README.md
├── src/ups/poo/buscaminas/
│   ├── aplicacion/AplicacionBuscaminas.java
│   ├── controlador/BuscaminasControlador.java
│   ├── vista/
│   │   ├── EntradaConsola.java
│   │   └── VistaConsola.java
│   ├── modelo/
│   │   ├── Matriz.java
│   │   ├── Tablero.java
│   │   ├── Casilla.java
│   │   ├── CasillaMina.java
│   │   ├── CasillaSegura.java
│   │   ├── Coordenada.java
│   │   ├── Jugador.java
│   │   └── EstadoPartida.java
│   └── excepciones/
│       ├── CasillaMarcadaException.java
│       ├── CasillaYaDescubiertaException.java
│       ├── CoordenadaInvalidaException.java
│       └── OpcionMenuInvalidaException.java
└── tests/ups/poo/buscaminas/pruebas/PruebasBuscaminas.java
```

| Archivo o carpeta | Para qué sirve |
| --- | --- |
| `src` | Contiene el código del juego. |
| `tests` | Contiene las comprobaciones del juego. |
| `.project` | Le dice a Eclipse el nombre del proyecto y que es Java. |
| `.classpath` | Señala `src` y `tests` como código, usa JavaSE-17 y guarda lo compilado en `bin`. |
| `.settings/org.eclipse.jdt.core.prefs` | Fija el nivel de compilación en Java 17. |
| `.settings/org.eclipse.core.resources.prefs` | Hace que Eclipse lea los archivos con la codificación UTF-8. |
| `.gitignore` | Evita subir archivos generados y ajustes locales que no hacen falta. Conserva los archivos de compatibilidad de Eclipse. |
| `bin` | Eclipse la crea al compilar. No hace falta incluirla al compartir el proyecto. |

Los archivos de Eclipse usan rutas relativas al proyecto. No dependen de la carpeta de un alumno o del profesor. Para compartirlos deben conservarse `.project`, `.classpath` y los dos archivos `.prefs` indicados arriba.

## 5. Arquitectura del código

La arquitectura es la forma de repartir el trabajo del programa. Aquí se usa una separación parecida a **Modelo, Vista y Controlador (MVC)**.

| Parte | Clases | Trabajo |
| --- | --- | --- |
| Inicio | `AplicacionBuscaminas` | Crea los objetos y permite jugar varias partidas. |
| Modelo | `Tablero`, `Matriz`, `Casilla`, sus clases hijas, `Coordenada`, `Jugador` y `EstadoPartida` | Guarda los datos y aplica las reglas. |
| Entrada | `EntradaConsola` | Lee lo que se escribe y revisa el formato del comando. Está en el paquete `vista`. |
| Vista | `VistaConsola` | Dibuja el tablero y muestra los mensajes. |
| Controlador | `BuscaminasControlador` | Recibe la jugada, pide la acción al modelo y actualiza los datos y la pantalla. |
| Excepciones | Las cuatro clases del paquete `excepciones` | Informan de jugadas que no se pueden realizar. |
| Pruebas | `PruebasBuscaminas` | Comprueba varios comportamientos del programa. |

### Recorrido de una jugada

```text
El jugador escribe A5
        ↓
EntradaConsola lee y revisa el formato
        ↓
BuscaminasControlador decide qué acción se pidió
        ↓
Coordenada convierte A5 en fila 0 y columna 4
        ↓
Tablero revisa las reglas y abre la casilla
        ↓
Jugador registra el movimiento y, si corresponde, el resultado
        ↓
VistaConsola muestra el tablero actualizado
```

Si ocurre un error de jugada, el controlador muestra el mensaje y permite intentar otra vez. El modelo no imprime el tablero, y la vista consulta los datos sin cambiar las casillas.

### Relaciones entre las clases

`Tablero` hereda de `Matriz<Casilla>`. Así usa las filas, columnas y posiciones de la matriz. `CasillaMina` y `CasillaSegura` heredan de `Casilla`, por eso comparten posición, estado abierto y bandera.

Un tablero contiene muchas casillas. El controlador trabaja con un tablero, un jugador y una vista. La aplicación crea esos objetos para que colaboren.

## 6. Palabras básicas del código

| Palabra | Explicación sencilla |
| --- | --- |
| Clase | Un tipo de objeto, como `Jugador` o `Tablero`. |
| Objeto | Una instancia creada con una clase, como `new Tablero()`. |
| Atributo | Un dato guardado en el objeto. Por ejemplo, `movimientos`. |
| Método | Una acción o consulta del objeto. Por ejemplo, `getMovimientos()`. |
| Constructor | Prepara un objeto al crearlo. Tiene el mismo nombre que la clase. |
| Parámetro | Un dato que recibe un método. En `getCasilla(fila, columna)` se reciben dos números. |
| Retorno | El dato que devuelve un método. `void` significa que no devuelve un dato. |
| `true` y `false` | Verdadero y falso. Se usan para respuestas de sí o no. |
| `public` | Se puede usar desde otras clases que tengan acceso al objeto. |
| `private` | Solo se usa dentro de la misma clase. |
| `protected` | Se puede usar en el mismo paquete y, con las reglas de Java, en clases hijas. |
| Sin palabra de acceso | El método se puede usar dentro del mismo paquete. En `Casilla` esto ayuda a que el modelo controle los cambios. |
| `static` | Pertenece a la clase. Se puede llamar sin crear un objeto de esa clase. |
| `final` | En un dato impide reasignarlo; en un método impide redefinirlo; en una clase impide crear clases hijas. |
| `abstract` | Deja una base que se completa en una clase hija. No se puede crear directamente un objeto de una clase abstracta. |
| `extends` | Indica que una clase hereda de otra. |
| `implements` | Indica que la clase cumple una interfaz. |
| `@Override` | Indica que se está dando una implementación de un método heredado o de una interfaz. |
| `enum` | Un grupo cerrado de valores, como los tres estados de la partida. |
| Genérico `<T>` | Permite que una clase trabaje con un tipo elegido. En `Matriz<Casilla>`, ese tipo es `Casilla`. |
| Excepción | Un aviso que interrumpe la acción actual y puede ser capturado con `catch`. |

En este proyecto se aplica **encapsulación** al guardar muchos datos como `private`; **herencia** en las casillas y la matriz; y **polimorfismo** cuando una variable de tipo `Casilla` usa el comportamiento de una mina o de una casilla segura.

`Casilla` y `Jugador` implementan `Serializable`. Eso permite que puedan participar en la serialización de Java, pero el juego actual no escribe ni lee partidas en archivos. `serialVersionUID` identifica la versión usada para esa serialización.

## 7. Clases, constructores y métodos

Esta parte describe todos los métodos y constructores escritos en los archivos Java, incluidos los privados y los de pruebas. Los métodos heredados se explican en la clase donde están escritos.

### 7.1. AplicacionBuscaminas

Archivo: [`AplicacionBuscaminas.java`](src/ups/poo/buscaminas/aplicacion/AplicacionBuscaminas.java).

Es el punto de inicio del programa.

| Método | Qué hace |
| --- | --- |
| `main(String[] args)` | Crea la vista y el jugador, muestra el título y abre la entrada de consola. Llama a `ejecutarPartidas`. Si se termina la entrada, muestra un aviso. Al final muestra las estadísticas y la despedida. No usa los argumentos `args`. |
| `ejecutarPartidas(EntradaConsola entrada, VistaConsola vista, Jugador jugador)` | Método privado que prepara cada partida. Reinicia los contadores de esa partida, crea un tablero y un controlador, y llama a `jugar`. Si se sale con `0`, termina. Si se gana o pierde, pregunta si se quiere jugar otra vez. |

El bloque `try (EntradaConsola entrada = ...)` cierra el lector al salir del bloque. Esto funciona porque `EntradaConsola` implementa `AutoCloseable`.

### 7.2. BuscaminasControlador

Archivo: [`BuscaminasControlador.java`](src/ups/poo/buscaminas/controlador/BuscaminasControlador.java).

Guarda referencias al tablero, al jugador y a la vista. Organiza los turnos.

| Método o constructor | Qué hace |
| --- | --- |
| `BuscaminasControlador(Tablero tablero, Jugador jugador, VistaConsola vista)` | Recibe y guarda los tres objetos con los que va a trabajar. |
| `jugar(EntradaConsola entrada)` | Muestra las instrucciones y el tablero. Pide jugadas mientras la partida está en curso. Devuelve `false` si se sale con `0` y `true` si termina con victoria o derrota. |
| `descubrirCasilla(int fila, int columna)` | Pide al tablero que abra la casilla. Si la acción se acepta, llama a `completarMovimientoValido`. Puede propagar las excepciones de coordenada, casilla abierta y casilla marcada. |
| `alternarBandera(int fila, int columna)` | Pide colocar o quitar una bandera. Usa la respuesta del tablero para actualizar las banderas del jugador y completa el movimiento. Puede propagar las excepciones de coordenada y casilla abierta. |
| `completarMovimientoValido()` | Método privado. Suma una jugada, registra el resultado si ya terminó la partida, y muestra el tablero y el resultado. Solo se llama después de una acción aceptada. |
| `procesarSiguienteJugada(EntradaConsola entrada)` | Método privado. Lee una jugada y la envía a `ejecutarJugada`. Captura los errores de jugada, muestra su mensaje y devuelve `true` para seguir intentando. |
| `ejecutarJugada(String jugada)` | Método privado. Si recibe `0`, muestra la salida y devuelve `false`. Si el comando empieza con `F `, prepara una acción de bandera. Convierte el texto en una coordenada y llama a la acción correcta. Devuelve `true` si no se pidió salir. |

### 7.3. EntradaConsola

Archivo: [`EntradaConsola.java`](src/ups/poo/buscaminas/vista/EntradaConsola.java).

Usa un `Scanner` para leer texto. El patrón `FORMATO_JUGADA` acepta `0`, una coordenada como `A5`, o una bandera como `F A5`. Ese patrón se prepara una sola vez y se reutiliza.

| Método o constructor | Qué hace |
| --- | --- |
| `EntradaConsola()` | Crea un `Scanner` conectado a `System.in`, que normalmente es el teclado. |
| `EntradaConsola(Scanner scanner)` | Usa un lector recibido. Las pruebas lo usan para simular lo que escribe una persona. |
| `leerJugada()` | Pide una jugada, quita espacios exteriores y la pasa a mayúsculas. Devuelve el texto si su formato se acepta. Si no, lanza `OpcionMenuInvalidaException`. Los límites A-J y 1-10 se comprueban después en `Coordenada`. |
| `deseaJugarOtraPartida()` | Pregunta si se quiere otra partida. Devuelve `true` con `s` y `false` con `n` o una respuesta vacía. Si se escribe otra cosa, vuelve a preguntar. |
| `leerLinea(String mensaje)` | Método privado. Muestra el mensaje y lee una línea sin espacios en los extremos. Si ya no hay entrada, lanza `NoSuchElementException`. |
| `close()` | Cierra el `Scanner`. Se ejecuta automáticamente al terminar el bloque de recursos de la aplicación o de una prueba. |

### 7.4. VistaConsola

Archivo: [`VistaConsola.java`](src/ups/poo/buscaminas/vista/VistaConsola.java).

Se encarga de escribir en la consola. Consulta el modelo para saber qué mostrar.

| Método | Qué hace |
| --- | --- |
| `mostrarInstrucciones()` | Muestra los comandos básicos y la leyenda de símbolos. |
| `mostrarPartida(Tablero tablero, Jugador jugador)` | Dibuja el tablero y muestra las minas totales, las jugadas de la partida y las derrotas acumuladas. El número de minas es el total del tablero, no un contador de minas restantes. |
| `mostrarTablero(Tablero tablero)` | Organiza el dibujo: encabezado, borde superior, todas las filas y borde inferior. |
| `imprimirEncabezado(int columnas)` | Método privado. Escribe los números de las columnas, alineados con las casillas. |
| `imprimirBorde(int columnas)` | Método privado. Dibuja una línea horizontal del ancho del tablero. |
| `imprimirFila(Tablero tablero, int fila)` | Método privado. Convierte el número de fila en una letra y muestra los símbolos de sus casillas. |
| `obtenerSimbolo(Casilla casilla, EstadoPartida estado)` | Método privado. Devuelve el símbolo de una casilla. Si la partida terminó y la casilla tiene mina, devuelve `*`. Revelar las minas en pantalla no cambia su estado en el modelo. |
| `mostrarResultado(EstadoPartida estado)` | Muestra el mensaje de victoria o derrota. Si la partida sigue en curso, no imprime un resultado. |
| `mostrarEstadisticas(Jugador jugador)` | Muestra las victorias y derrotas acumuladas durante la ejecución. |
| `mostrarMensaje(String mensaje)` | Imprime una línea de texto recibida. |

### 7.5. Matriz<T>

Archivo: [`Matriz.java`](src/ups/poo/buscaminas/modelo/Matriz.java).

Es una clase abstracta que guarda una matriz de elementos. El tablero la usa con elementos de tipo `Casilla`.

| Método o constructor | Qué hace |
| --- | --- |
| `Matriz(T[][] elementos)` | Constructor protegido. Rechaza una matriz nula, vacía o con filas de distinto tamaño. Copia el arreglo exterior y cada fila. Los objetos que están dentro siguen siendo los mismos; no hace copias de cada objeto. Lanza `IllegalArgumentException` si la estructura no sirve. |
| `getFilas()` | Devuelve la cantidad de filas. |
| `getColumnas()` | Devuelve la cantidad de columnas. |
| `esCoordenadaValida(int fila, int columna)` | Devuelve `true` cuando los índices están dentro de la matriz; si no, devuelve `false`. Los índices empiezan en cero. |
| `getElemento(int fila, int columna)` | Método protegido. Devuelve el elemento de una posición. No añade una validación propia; el código que lo llama debe usar índices válidos. |
| `setElemento(int fila, int columna, T elemento)` | Método protegido. Coloca un elemento en una posición. Se usa al crear o reemplazar casillas del tablero. |

Los cinco métodos son `final`: una clase hija puede usarlos, pero no cambiar su implementación.

### 7.6. Tablero

Archivo: [`Tablero.java`](src/ups/poo/buscaminas/modelo/Tablero.java).

Aplica las reglas del juego. Hereda de `Matriz<Casilla>`. Las constantes `FILAS` y `COLUMNAS` valen 10; `TOTAL_MINAS` vale 10. `TOTAL_CASILLAS` es 100.

Guarda la cantidad de minas elegida para ese tablero, cuántas casillas seguras están abiertas y el estado de la partida.

| Método o constructor | Qué hace |
| --- | --- |
| `Tablero()` | Crea la partida normal de 10 × 10 con 10 minas. Llama al otro constructor. |
| `Tablero(int totalMinas)` | Mantiene el tamaño 10 × 10, pero recibe la cantidad de minas. Se usa en las pruebas para crear, por ejemplo, un tablero sin minas. Prepara la matriz y llama a `reiniciar`. |
| `crearMatriz(int totalMinas)` | Método privado y estático. Acepta de 0 a 99 minas, para que quede al menos una casilla segura. Devuelve el arreglo de casillas de 10 × 10. Una cantidad inválida causa `IllegalArgumentException`. |
| `reiniciar()` | Reemplaza las casillas, pone en cero el contador de seguras abiertas, cambia el estado a `EN_CURSO`, distribuye las minas y calcula los números vecinos. Conserva la cantidad de minas. No reinicia por sí mismo los datos de `Jugador`. |
| `crearCasillasSeguras()` | Método privado. Llena todas las posiciones con nuevas casillas seguras, ocultas y sin bandera. |
| `colocarMinasAleatorias()` | Método privado. Toma posiciones de la lista mezclada y reemplaza esas casillas por minas. Convierte cada posición en fila y columna con división y resto. |
| `generarPosicionesAleatorias()` | Método privado. Crea la lista de números del 0 al 99 y la mezcla con `Collections.shuffle`. Devuelve posiciones sin repetir. |
| `calcularMinasAdyacentes()` | Método privado. Recorre las casillas seguras y guarda en cada una cuántas minas tiene alrededor. |
| `contarMinasVecinas(int fila, int columna)` | Método privado. Revisa las vecinas de una posición y devuelve cuántas tienen mina. |
| `obtenerVecinas(int fila, int columna)` | Método privado. Devuelve las casillas cercanas que están dentro del tablero. No incluye la casilla central. Una esquina tiene 3 vecinas, un borde sin esquina tiene 5 y una casilla interior tiene 8. |
| `getCasilla(int fila, int columna)` | Devuelve una casilla. Si los índices quedan fuera del tablero, lanza `IndexOutOfBoundsException`. |
| `descubrirCasilla(int fila, int columna)` | Revisa que se pueda abrir la casilla. Si tiene bandera, lanza `CasillaMarcadaException`. Si tiene mina, la abre, pone `PERDIDA` y devuelve `true`. Si es segura, abre la región, revisa la victoria y devuelve `false`. También puede lanzar las excepciones de coordenada, casilla abierta o partida terminada. |
| `alternarBandera(int fila, int columna)` | Coloca o quita la bandera de una casilla oculta. Devuelve `true` si quedó marcada o `false` si quedó sin bandera. Valida la partida, la coordenada y que la casilla no esté abierta. |
| `obtenerCasillaOculta(int fila, int columna)` | Método privado. Revisa primero que la partida siga activa, luego la coordenada y por último que la casilla esté oculta. Devuelve la casilla o lanza el error correspondiente. |
| `descubrir(Casilla casilla)` | Método privado. Marca una casilla como abierta. Si es segura, suma uno al contador de seguras abiertas. Quien lo llama evita abrir la misma casilla dos veces. |
| `descubrirRegionRecursivamente(Casilla casilla)` | Método privado que se llama a sí mismo. Se detiene ante una casilla abierta, marcada o con mina. Abre las seguras; si no tienen minas alrededor, continúa con sus vecinas. |
| `validarCoordenada(int fila, int columna)` | Método privado. Lanza `CoordenadaInvalidaException` si los índices quedan fuera del tablero. Si son válidos, no hace cambios. |
| `comprobarPartidaEnCurso()` | Método privado. Lanza `IllegalStateException` si la partida ya está ganada o perdida. |
| `todasLasCasillasSegurasDescubiertas()` | Devuelve `true` si el contador de seguras abiertas es igual a `100 - totalMinas`. Esa es la condición para ganar. |
| `getTotalMinas()` | Devuelve la cantidad de minas de ese tablero. |
| `getCasillasSegurasDescubiertas()` | Devuelve el total de seguras abiertas, incluidas las que abrió la recursividad. No cuenta las minas. |
| `getEstado()` | Devuelve `EN_CURSO`, `GANADA` o `PERDIDA`. |

El programa normal siempre crea `new Tablero()`. Por eso el usuario no elige el tamaño ni la cantidad de minas desde la consola.

### 7.7. Casilla

Archivo: [`Casilla.java`](src/ups/poo/buscaminas/modelo/Casilla.java).

Es la clase abstracta común de las casillas. Guarda una fila, una columna y dos estados: si está descubierta y si tiene bandera. La posición no cambia después de construirla.

| Método o constructor | Qué hace |
| --- | --- |
| `Casilla(int fila, int columna)` | Guarda la posición. Los estados descubierta y marcada empiezan en `false`. No valida por sí mismo los límites del tablero. |
| `getFila()` | Devuelve el índice de fila, que empieza en cero. |
| `getColumna()` | Devuelve el índice de columna, que empieza en cero. |
| `isDescubierta()` | Indica si la casilla está abierta. |
| `descubrir()` | Cambia el estado a descubierta. Tiene acceso de paquete: se usa dentro del modelo. Las validaciones se hacen en `Tablero`. |
| `isMarcada()` | Indica si tiene bandera. |
| `alternarBandera()` | Coloca o quita la bandera si la casilla no está abierta. Si ya está abierta, no cambia nada. Tiene acceso de paquete. |
| `tieneMina()` | Método abstracto. Cada clase hija dice si tiene mina. |
| `getSimboloDescubierto()` | Método abstracto. Cada clase hija decide su símbolo cuando está abierta. |
| `getSimboloVisible(char simboloOculta, char simboloBandera)` | Devuelve el símbolo de bandera o de casilla oculta si sigue cerrada. Si está abierta, pide el símbolo a `getSimboloDescubierto`. |

### 7.8. CasillaMina

Archivo: [`CasillaMina.java`](src/ups/poo/buscaminas/modelo/CasillaMina.java).

Es una casilla que contiene una mina. Hereda los datos y estados de `Casilla`.

| Método o constructor | Qué hace |
| --- | --- |
| `CasillaMina(int fila, int columna)` | Envía la posición al constructor de `Casilla` con `super`. |
| `tieneMina()` | Siempre devuelve `true`. |
| `getSimboloDescubierto()` | Devuelve el carácter `*`. |

### 7.9. CasillaSegura

Archivo: [`CasillaSegura.java`](src/ups/poo/buscaminas/modelo/CasillaSegura.java).

Es una casilla sin mina. Guarda `minasAdyacentes`, que indica cuántas minas hay en sus vecinas.

| Método o constructor | Qué hace |
| --- | --- |
| `CasillaSegura(int fila, int columna)` | Envía la posición al constructor de `Casilla`. El contador de minas vecinas empieza en cero. |
| `getMinasAdyacentes()` | Devuelve la cantidad de minas vecinas. |
| `setMinasAdyacentes(int minasAdyacentes)` | Guarda un número de 0 a 8. Si recibe otro valor, lanza `IllegalArgumentException`. Tiene acceso de paquete y se usa al preparar el tablero. |
| `sinMinasAlrededor()` | Devuelve `true` cuando el contador de minas vecinas vale cero. |
| `tieneMina()` | Siempre devuelve `false`. |
| `getSimboloDescubierto()` | Devuelve `.` cuando no tiene minas alrededor. Si tiene alguna, devuelve el carácter del número de 1 a 8. |

### 7.10. Coordenada

Archivo: [`Coordenada.java`](src/ups/poo/buscaminas/modelo/Coordenada.java).

Guarda una fila y una columna. Convierte el texto del jugador en índices para la matriz.

| Método o constructor | Qué hace |
| --- | --- |
| `Coordenada(int fila, int columna)` | Guarda directamente los índices recibidos. El constructor no revisa sus límites; `desdeTexto` sí los revisa. |
| `desdeTexto(String texto, int filas, int columnas)` | Método estático. Quita espacios exteriores, convierte a mayúsculas y busca una letra con uno o dos dígitos. Convierte la letra y el número en índices desde cero. Devuelve una coordenada válida o lanza `CoordenadaInvalidaException`. Si recibe `null`, lo trata como texto vacío y lo rechaza. |
| `getFila()` | Devuelve el índice de fila. |
| `getColumna()` | Devuelve el índice de columna. |

Ejemplos: `A1` se convierte en `(0, 0)`, `B5` en `(1, 4)` y `J10` en `(9, 9)`.

### 7.11. Jugador

Archivo: [`Jugador.java`](src/ups/poo/buscaminas/modelo/Jugador.java).

Guarda el nombre, las jugadas, las banderas, el resultado de la partida y las victorias y derrotas de la sesión.

| Método o constructor | Qué hace |
| --- | --- |
| `Jugador(String nombre)` | Valida el nombre con `setNombre` y prepara los datos de la primera partida con `reiniciarPartida`. Las victorias y derrotas empiezan en cero. |
| `getNombre()` | Devuelve el nombre. |
| `setNombre(String nombre)` | Rechaza `null`, un texto vacío o solo espacios con `IllegalArgumentException`. Guarda un nombre válido sin espacios exteriores. |
| `getMovimientos()` | Devuelve las jugadas válidas de la partida actual. |
| `incrementarMovimientos()` | Suma uno al contador de jugadas. |
| `getBanderasColocadas()` | Devuelve cuántas banderas están registradas para la partida actual. |
| `actualizarBanderas(boolean banderaColocada)` | Suma una bandera si recibe `true`. Si recibe `false`, resta una cuando el contador es mayor que cero. No permite que el contador se vuelva negativo. |
| `isGanador()` | Devuelve `true` si el resultado registrado de la partida es `GANADA`. |
| `isDerrotado()` | Devuelve `true` si el resultado registrado es `PERDIDA`. |
| `getVictorias()` | Devuelve las victorias acumuladas. |
| `getDerrotas()` | Devuelve las derrotas acumuladas. |
| `registrarResultado(EstadoPartida resultado)` | Recibe el estado del tablero. Si sigue en curso, no suma nada. Si la partida del jugador aún no tenía resultado y recibe un estado final, lo guarda y suma una victoria o derrota. Las llamadas repetidas después de registrar el final no vuelven a sumarlo. El controlador le pasa estados válidos del tablero. |
| `reiniciarPartida()` | Pone en cero las jugadas y las banderas, y cambia el resultado a `EN_CURSO`. Mantiene el nombre y las victorias y derrotas de la sesión. |

### 7.12. EstadoPartida

Archivo: [`EstadoPartida.java`](src/ups/poo/buscaminas/modelo/EstadoPartida.java).

Es un `enum`. No declara métodos propios. Define estos valores:

| Valor | Significado |
| --- | --- |
| `EN_CURSO` | Se pueden seguir haciendo jugadas. |
| `GANADA` | Se abrieron todas las casillas seguras. |
| `PERDIDA` | Se abrió una mina. |

Salir con `0` no crea otro estado: el controlador devuelve `false` y la aplicación termina sin registrar una derrota.

### 7.13. Clases de excepciones

Las cuatro heredan de `Exception`. Cada una tiene dos constructores y no declara otros métodos. Heredan `getMessage()`, que permite leer el mensaje.

| Constructor | Qué hace |
| --- | --- |
| `CasillaMarcadaException()` | Usa el mensaje que pide quitar la bandera antes de abrir la casilla. |
| `CasillaMarcadaException(String mensaje)` | Usa el mensaje recibido. |
| `CasillaYaDescubiertaException()` | Usa el mensaje que indica que la casilla ya está descubierta. |
| `CasillaYaDescubiertaException(String mensaje)` | Usa el mensaje recibido. |
| `CoordenadaInvalidaException()` | Usa un mensaje general que pide una coordenada válida, como A5. |
| `CoordenadaInvalidaException(String mensaje)` | Usa el mensaje recibido. El programa lo usa para explicar el formato o los límites. |
| `OpcionMenuInvalidaException()` | Usa el mensaje que recuerda los comandos A5, F A5 y 0. |
| `OpcionMenuInvalidaException(String mensaje)` | Usa el mensaje recibido. |

Los archivos están en [`src/ups/poo/buscaminas/excepciones`](src/ups/poo/buscaminas/excepciones).

### 7.14. PruebasBuscaminas

Archivo: [`PruebasBuscaminas.java`](tests/ups/poo/buscaminas/pruebas/PruebasBuscaminas.java).

Esta clase ejecuta comprobaciones sin JUnit. Tiene sus propios métodos para comparar valores y avisar si algo falla.

| Método | Qué hace |
| --- | --- |
| `main(String[] args)` | Ejecuta los 11 grupos de pruebas, muestra el resumen y termina con un error si no se completaron correctamente. Permite propagar excepciones de las pruebas. |
| `marcarOk(String nombre)` | Método privado. Suma un grupo ejecutado y exitoso, y muestra su nombre con `[OK]`. |
| `probarInicializacionTablero()` | Revisa tamaño, estado inicial, casillas ocultas y distribución de 10 minas y 90 seguras. |
| `probarCoordenadas()` | Comprueba conversiones como A1 y J10, y el rechazo de coordenadas fuera del tablero o con formato incorrecto. |
| `assertThrowsCoordenadaInvalida(String texto, int filas, int cols)` | Comprueba que convertir ese texto lance `CoordenadaInvalidaException`. |
| `probarObtenerVecinas()` | Comprueba 3 vecinas en una esquina, 5 en un borde y 8 en el interior. |
| `probarBanderasYExcepcionesCasilla()` | Coloca y quita una bandera. Comprueba el rechazo de abrir una casilla marcada, abrir otra vez una ya abierta y poner bandera en una abierta. |
| `probarDescubrirRegionRecursivamente()` | Abre un tablero sin minas y comprueba que se abran sus 100 casillas. También comprueba que una casilla numerada no expanda la región. |
| `probarDerrotaYPartidaFinalizada()` | Busca y abre una mina, comprueba la derrota y revisa que se bloqueen las acciones posteriores. |
| `probarVictoria()` | Abre todas las seguras y comprueba que el tablero quede ganado. |
| `probarJugador()` | Revisa banderas, movimientos, resultados sin duplicar y reinicio de contadores conservando las estadísticas. |
| `probarEntradaConsola()` | Usa texto simulado. Comprueba comandos, mayúsculas, opciones inválidas y respuestas para otra partida. |
| `probarControlador()` | Comprueba la relación entre banderas, movimientos, salida con 0 y registro de una victoria. |
| `probarVistaConsola()` | Guarda temporalmente la salida en memoria y revisa que incluya la línea de estado y el mensaje de victoria. Al final restaura la salida normal. |
| `invocarObtenerVecinas(Tablero tablero, int fila, int columna)` | Usa reflexión para llamar al método privado `obtenerVecinas` durante la prueba. Devuelve su lista de vecinas. |
| `assertEquals(int esperado, int actual, String mensaje)` | Compara dos enteros. Si son distintos, lanza `AssertionError` con el mensaje y los valores. |
| `assertEquals(char esperado, char actual, String mensaje)` | Hace la misma comparación para caracteres. |
| `assertEquals(Object esperado, Object actual, String mensaje)` | Compara objetos usando `equals`, y trata el caso en que el esperado sea `null`. |
| `assertTrue(boolean condicion, String mensaje)` | Lanza `AssertionError` si la condición es falsa. |
| `assertFalse(boolean condicion, String mensaje)` | Lanza `AssertionError` si la condición es verdadera. |

Salvo `main`, todos los métodos de esta tabla son privados y estáticos. Los tres `assertEquals` son una **sobrecarga**: comparten nombre, pero reciben distintos tipos.

Las pruebas paran cuando aparece un error sin capturar. El resumen de 11/11 indica que pasaron los 11 grupos, cada uno con varias comprobaciones. No significa que se hayan probado todas las entradas posibles.

## 8. Excepciones y errores

Una excepción evita que una acción inválida siga adelante. `throw` lanza el aviso, `throws` declara que un método puede pasarlo al que lo llama y `catch` lo captura para decidir qué hacer.

### 8.1. Excepciones del proyecto

| Excepción | Dónde se lanza | Ejemplo y respuesta |
| --- | --- | --- |
| `OpcionMenuInvalidaException` | `EntradaConsola.leerJugada()` | Escribir `hola` o `3` no tiene formato de jugada. Se muestra la ayuda y se pide otra jugada. Aunque su nombre dice menú, se usa para los comandos de texto actuales. |
| `CoordenadaInvalidaException` | `Coordenada.desdeTexto()` o `Tablero.validarCoordenada()` | `K1` tiene formato de coordenada, pero está fuera del tablero. Se muestran los límites y se permite intentar otra vez. Una llamada directa a `desdeTexto` también rechaza formatos incorrectos. |
| `CasillaYaDescubiertaException` | `Tablero.obtenerCasillaOculta()` | Abrir otra vez una casilla abierta, o intentar ponerle bandera. Se informa del problema sin sumar una jugada. |
| `CasillaMarcadaException` | `Tablero.descubrirCasilla()` | Abrir una casilla que tiene bandera. Se pide quitarla primero. |

Estas excepciones son **verificadas** porque heredan de `Exception`. El código debe capturarlas o indicar que puede lanzarlas. En el turno normal terminan capturadas por `procesarSiguienteJugada`.

### 8.2. Avisos que ya existen en Java

| Tipo | Dónde se usa | Qué significa |
| --- | --- | --- |
| `IllegalArgumentException` | Constructores de `Matriz` y preparación de `Tablero`, `Jugador.setNombre` y `CasillaSegura.setMinasAdyacentes` | Se pasó un dato que no sirve: matriz inválida, minas fuera de 0-99, nombre vacío o minas vecinas fuera de 0-8. |
| `IllegalStateException` | `Tablero.comprobarPartidaEnCurso()` | Se intentó jugar cuando el tablero ya estaba ganado o perdido. El controlador puede capturarla y mostrar el mensaje. |
| `IndexOutOfBoundsException` | `Tablero.getCasilla()` | Un acceso directo pidió una posición fuera de la matriz. Las jugadas normales revisan la coordenada antes de llegar a ese acceso. |
| `NoSuchElementException` | `EntradaConsola.leerLinea()` | Ya no hay líneas de entrada. La aplicación la captura, cierra el lector y muestra las estadísticas finales sin sumar una derrota. |
| `AssertionError` | Métodos de comprobación en `PruebasBuscaminas` | Una prueba no obtuvo el resultado esperado. Es un error de prueba, no una excepción de jugada. |

Las primeras cuatro son excepciones no verificadas de Java. `AssertionError` pertenece a la familia `Error`. Las validaciones de argumentos de construcción no se usan como mensajes habituales de una jugada.

Abrir una mina tampoco lanza una excepción: es una acción válida del juego que cambia el estado a `PERDIDA`.

## 9. Cómo funciona la recursividad

La recursividad ocurre cuando un método se llama a sí mismo para hacer el mismo trabajo con otros datos. Aquí se usa en `Tablero.descubrirRegionRecursivamente` para abrir una zona vacía y sus bordes numerados.

El recorrido es este:

1. Recibe una casilla.
2. Si ya está abierta, tiene bandera o contiene una mina, termina esa llamada. Este es el caso que detiene el recorrido.
3. Si es segura y se puede abrir, la descubre y aumenta el contador de seguras abiertas.
4. Si tiene un número, termina después de abrirla.
5. Si no tiene minas alrededor, pide sus vecinas a `obtenerVecinas`.
6. Se llama a sí mismo con cada vecina.

La casilla se abre **antes** de visitar a sus vecinas. Así, cuando una vecina intenta volver a ella, encuentra que ya está abierta y se detiene. Esto evita repetir el conteo y dar vueltas sin terminar.

No se abren las minas ni las casillas con bandera. Las vecinas fuera del tablero no entran en la lista. En un tablero de prueba con cero minas, abrir A1 termina abriendo las 100 casillas y produce la victoria.

El mismo método `obtenerVecinas` se usa para contar minas alrededor y para esta expansión. Así ambas partes trabajan con las mismas reglas de posiciones vecinas.

## 10. Pruebas del proyecto

### Ejecutarlas en Eclipse

1. Abre la carpeta de código `tests`.
2. Abre el paquete `ups.poo.buscaminas.pruebas`.
3. Pulsa con el botón derecho sobre `PruebasBuscaminas.java`.
4. Elige **Run As > Java Application**.
5. Mira el resultado en **Console**. No hace falta escribir jugadas para estas pruebas.

Si todo termina bien, la última parte muestra:

```text
RESULTADO: 11/11 pruebas exitosas.
```

No se usa **Run As > JUnit Test**, porque las comprobaciones están hechas dentro de la propia clase.

Se comprobó la compilación con nivel Java 17 mediante `javac` y el compilador de Eclipse, y los 11 grupos pasaron en ambos casos. También se comprobó el inicio del juego y la salida con `0` sin sumar derrotas. La ejecución de esa comprobación se hizo con Java 25 y clases compiladas para Java 17.

## 11. Compilar desde PowerShell

Esta forma es opcional. En Eclipse basta con importar el proyecto y usar **Run As > Java Application**.

Abre PowerShell en la carpeta principal del proyecto. Los comandos `java` y `javac` deben corresponder a un JDK 17 o posterior. Ejecuta el siguiente bloque para compilar el juego y las pruebas en `out`:

```powershell
$fuentesJuego = (Get-ChildItem -Recurse -LiteralPath .\src -Filter *.java).FullName
$fuentesPruebas = (Get-ChildItem -Recurse -LiteralPath .\tests -Filter *.java).FullName
javac --release 17 -encoding UTF-8 -d out $fuentesJuego $fuentesPruebas
```

Si la compilación termina correctamente, ejecuta el juego:

```powershell
java -Dfile.encoding=UTF-8 -cp out ups.poo.buscaminas.aplicacion.AplicacionBuscaminas
```

Para ejecutar las pruebas:

```powershell
java -Dfile.encoding=UTF-8 -cp out ups.poo.buscaminas.pruebas.PruebasBuscaminas
```

La opción `--release 17` fija el nivel de Java y sus funciones disponibles. `-encoding UTF-8` indica cómo leer los archivos fuente. `-d out` guarda allí las clases compiladas y `-cp out` indica dónde buscarlas al ejecutar.

## 12. Problemas comunes

| Problema | Qué revisar |
| --- | --- |
| El proyecto no aparece al importarlo. | Selecciona la carpeta donde está `.project`, no solamente `src`. Si el ZIP tiene varias carpetas, entra hasta la correcta. |
| Eclipse dice que el proyecto ya existe. | Búscalo en el mismo workspace. Ábrelo si está cerrado. Si quieres revisar otra copia aparte, usa otro workspace. |
| No aparece Project Explorer. | Ve a **Window > Show View > Project Explorer**. |
| Hay errores en `instanceof` con una variable. | Comprueba el nivel Java 17 y el JDK del proyecto. Esa forma no funciona con Java 8. |
| Aparece `Unbound classpath container` o falta JavaSE-17. | Registra un JDK compatible y asígnalo a JavaSE-17 en **Installed JREs > Execution Environments**. |
| `javac` no se reconoce. | Revisa que instalaste un JDK y que su carpeta `bin` está en el PATH. Abre una terminal nueva después de instalarlo. |
| `java -version` muestra Java 8. | Revisa el orden del PATH. Eclipse puede tener un Java distinto al de la terminal; revisa también Installed JREs. |
| No se puede escribir una jugada. | Haz clic dentro de Console y comprueba que ejecutaste `AplicacionBuscaminas`, no la clase de pruebas. |
| Las tildes se ven mal. | Revisa UTF-8 en las propiedades del proyecto y, si hace falta, en **Run Configurations > Common > Encoding**. |
| Sale un número de minas aunque se pongan banderas. | Ese dato muestra las minas totales del tablero; no resta las banderas. |

Para revisar el funcionamiento, se puede empezar por `AplicacionBuscaminas.main`, seguir con `BuscaminasControlador.jugar` y luego leer las reglas en `Tablero`.
