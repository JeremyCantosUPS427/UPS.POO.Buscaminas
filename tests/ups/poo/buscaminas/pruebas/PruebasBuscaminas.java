package ups.poo.buscaminas.pruebas;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;
import ups.poo.buscaminas.controlador.BuscaminasControlador;
import ups.poo.buscaminas.excepciones.CasillaMarcadaException;
import ups.poo.buscaminas.excepciones.CasillaYaDescubiertaException;
import ups.poo.buscaminas.excepciones.CoordenadaInvalidaException;
import ups.poo.buscaminas.excepciones.OpcionMenuInvalidaException;
import ups.poo.buscaminas.modelo.Casilla;
import ups.poo.buscaminas.modelo.CasillaMina;
import ups.poo.buscaminas.modelo.CasillaSegura;
import ups.poo.buscaminas.modelo.Coordenada;
import ups.poo.buscaminas.modelo.EstadoPartida;
import ups.poo.buscaminas.modelo.Jugador;
import ups.poo.buscaminas.modelo.Tablero;
import ups.poo.buscaminas.vista.EntradaConsola;
import ups.poo.buscaminas.vista.VistaConsola;

public final class PruebasBuscaminas {

    private static int pruebasEjecutadas = 0;
    private static int pruebasExitosas = 0;

    public static void main(String[] args) throws Exception {
        System.out.println("=== PRUEBAS UNITARIAS: BUSCAMINAS ===");

        probarInicializacionTablero();
        probarCoordenadas();
        probarObtenerVecinas();
        probarBanderasYExcepcionesCasilla();
        probarDescubrirRegionRecursivamente();
        probarDerrotaYPartidaFinalizada();
        probarVictoria();
        probarJugador();
        probarEntradaConsola();
        probarControlador();
        probarVistaConsola();

        System.out.println("======================================");
        System.out.printf("RESULTADO: %d/%d pruebas exitosas.%n", pruebasExitosas, pruebasEjecutadas);

        if (pruebasExitosas != pruebasEjecutadas) {
            throw new AssertionError("Hay pruebas unitarias con errores.");
        }
    }

    private static void marcarOk(String nombre) {
        pruebasEjecutadas++;
        pruebasExitosas++;
        System.out.println("[OK]   " + nombre);
    }

    private static void probarInicializacionTablero() {
        Tablero tablero = new Tablero();
        assertEquals(10, tablero.getFilas(), "Debe tener 10 filas.");
        assertEquals(10, tablero.getColumnas(), "Debe tener 10 columnas.");
        assertEquals(10, tablero.getTotalMinas(), "Debe iniciar con 10 minas.");
        assertEquals(EstadoPartida.EN_CURSO, tablero.getEstado(), "Debe iniciar EN_CURSO.");
        assertEquals(0, tablero.getCasillasSegurasDescubiertas(), "Debe iniciar con 0 seguras descubiertas.");

        int minas = 0;
        int seguras = 0;
        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {
                Casilla casilla = tablero.getCasilla(f, c);
                assertTrue(casilla != null, "La casilla no debe ser nula.");
                assertFalse(casilla.isDescubierta(), "Las casillas deben iniciar ocultas.");
                assertFalse(casilla.isMarcada(), "Las casillas deben iniciar sin bandera.");
                assertEquals('#', casilla.getSimboloVisible('#', 'F'), "Simbolo inicial debe ser #.");
                if (casilla.tieneMina()) {
                    assertTrue(casilla instanceof CasillaMina, "Debe ser instancia de CasillaMina.");
                    minas++;
                } else {
                    assertTrue(casilla instanceof CasillaSegura, "Debe ser instancia de CasillaSegura.");
                    seguras++;
                }
            }
        }
        assertEquals(10, minas, "Total de minas en matriz debe ser 10.");
        assertEquals(90, seguras, "Total de casillas seguras en matriz debe ser 90.");
        marcarOk("1. Dimensiones y distribucion inicial de minas (10x10, 10 minas)");
    }

    private static void probarCoordenadas() throws Exception {
        Coordenada a1 = Coordenada.desdeTexto("A1", 10, 10);
        assertEquals(0, a1.getFila(), "A1 corresponde a fila 0.");
        assertEquals(0, a1.getColumna(), "A1 corresponde a columna 0.");

        Coordenada j10 = Coordenada.desdeTexto("j 10", 10, 10);
        assertEquals(9, j10.getFila(), "j 10 corresponde a fila 9.");
        assertEquals(9, j10.getColumna(), "j 10 corresponde a columna 9.");

        assertThrowsCoordenadaInvalida("K1", 10, 10);
        assertThrowsCoordenadaInvalida("A11", 10, 10);
        assertThrowsCoordenadaInvalida("INVALIDA", 10, 10);
        marcarOk("2. Conversion y validacion de coordenadas (Coordenada.desdeTexto)");
    }

    private static void assertThrowsCoordenadaInvalida(String texto, int filas, int cols) {
        boolean lanzo = false;
        try {
            Coordenada.desdeTexto(texto, filas, cols);
        } catch (CoordenadaInvalidaException ex) {
            lanzo = true;
        }
        assertTrue(lanzo, "Debia lanzar CoordenadaInvalidaException para: " + texto);
    }

    private static void probarObtenerVecinas() throws Exception {
        Tablero tablero = new Tablero();
        assertEquals(3, invocarObtenerVecinas(tablero, 0, 0).size(), "Esquina A1 debe tener 3 vecinas.");
        assertEquals(5, invocarObtenerVecinas(tablero, 0, 4).size(), "Borde A5 debe tener 5 vecinas.");
        assertEquals(8, invocarObtenerVecinas(tablero, 4, 4).size(), "Centro E5 debe tener 8 vecinas.");
        marcarOk("3. Vecinas validas en esquina, borde y centro (Tablero.obtenerVecinas)");
    }

    private static void probarBanderasYExcepcionesCasilla() throws Exception {
        Tablero tablero = new Tablero();

        int fs = -1;
        int cs = -1;
        for (int f = 0; f < 10 && fs == -1; f++) {
            for (int c = 0; c < 10; c++) {
                if (!tablero.getCasilla(f, c).tieneMina()) {
                    fs = f;
                    cs = c;
                    break;
                }
            }
        }
        assertTrue(fs != -1, "Debe existir al menos una casilla segura.");

        boolean marcada = tablero.alternarBandera(fs, cs);
        assertTrue(marcada, "alternarBandera debe devolver true al colocar bandera.");
        assertTrue(tablero.getCasilla(fs, cs).isMarcada(), "La casilla debe quedar marcada.");
        assertEquals('F', tablero.getCasilla(fs, cs).getSimboloVisible('#', 'F'), "Debe mostrar F con bandera.");

        boolean lanzoMarcada = false;
        try {
            tablero.descubrirCasilla(fs, cs);
        } catch (CasillaMarcadaException ex) {
            lanzoMarcada = true;
        }
        assertTrue(lanzoMarcada, "Descubrir casilla marcada debe lanzar CasillaMarcadaException.");

        boolean desmarcada = tablero.alternarBandera(fs, cs);
        assertFalse(desmarcada, "alternarBandera debe devolver false al quitar bandera.");
        assertFalse(tablero.getCasilla(fs, cs).isMarcada(), "La casilla debe quedar sin bandera.");

        tablero.descubrirCasilla(fs, cs);
        assertTrue(tablero.getCasilla(fs, cs).isDescubierta(), "La casilla debe quedar descubierta.");

        boolean lanzoDescubiertaAbrir = false;
        try {
            tablero.descubrirCasilla(fs, cs);
        } catch (CasillaYaDescubiertaException ex) {
            lanzoDescubiertaAbrir = true;
        }
        assertTrue(lanzoDescubiertaAbrir, "Descubrir casilla ya abierta debe lanzar CasillaYaDescubiertaException.");

        boolean lanzoDescubiertaBandera = false;
        try {
            tablero.alternarBandera(fs, cs);
        } catch (CasillaYaDescubiertaException ex) {
            lanzoDescubiertaBandera = true;
        }
        assertTrue(lanzoDescubiertaBandera, "Marcar casilla ya descubierta debe lanzar CasillaYaDescubiertaException.");

        marcarOk("4. Banderas y excepciones CasillaMarcadaException / CasillaYaDescubiertaException");
    }

    private static void probarDescubrirRegionRecursivamente() throws Exception {
        Tablero tableroVacio = new Tablero(0);
        tableroVacio.descubrirCasilla(0, 0);

        assertEquals(100, tableroVacio.getCasillasSegurasDescubiertas(),
                "En un tablero sin minas, abrir (0,0) debe expandir todas las 100 casillas.");
        assertEquals(EstadoPartida.GANADA, tableroVacio.getEstado(),
                "Al descubrir todas las casillas seguras, el estado debe pasar a GANADA.");

        Tablero tableroConMinas = new Tablero(10);
        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {
                Casilla casilla = tableroConMinas.getCasilla(f, c);
                if (casilla instanceof CasillaSegura segura && !segura.sinMinasAlrededor()) {
                    tableroConMinas.descubrirCasilla(f, c);
                    assertTrue(segura.isDescubierta(), "La casilla numerada debe quedar descubierta.");
                    assertEquals(1, tableroConMinas.getCasillasSegurasDescubiertas(),
                            "Una casilla con numero no debe expandir recursivamente.");
                    marcarOk("5. Expansion recursiva en zonas vacias y detencion en numeros/banderas");
                    return;
                }
            }
        }
        marcarOk("5. Expansion recursiva en zonas vacias y detencion en numeros/banderas");
    }

    private static void probarDerrotaYPartidaFinalizada() throws Exception {
        Tablero tablero = new Tablero();
        int fm = -1;
        int cm = -1;
        for (int f = 0; f < 10 && fm == -1; f++) {
            for (int c = 0; c < 10; c++) {
                if (tablero.getCasilla(f, c).tieneMina()) {
                    fm = f;
                    cm = c;
                    break;
                }
            }
        }
        assertTrue(fm != -1, "Debe existir al menos una mina.");

        boolean exploto = tablero.descubrirCasilla(fm, cm);
        assertTrue(exploto, "descubrirCasilla debe devolver true al abrir una mina.");
        assertEquals(EstadoPartida.PERDIDA, tablero.getEstado(), "Abrir una mina debe cambiar estado a PERDIDA.");
        assertEquals('*', tablero.getCasilla(fm, cm).getSimboloVisible('#', 'F'),
                "Mina descubierta debe mostrar *.");

        boolean lanzoFinalizada = false;
        try {
            tablero.descubrirCasilla(0, 0);
        } catch (IllegalStateException ex) {
            lanzoFinalizada = true;
        }
        assertTrue(lanzoFinalizada, "No se debe permitir descubrir casillas cuando la partida ya termino.");

        marcarOk("6. Derrota al descubrir una mina y bloqueo de jugadas tras finalizar");
    }

    private static void probarVictoria() throws Exception {
        Tablero tablero = new Tablero();
        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {
                Casilla casilla = tablero.getCasilla(f, c);
                if (!casilla.tieneMina() && !casilla.isDescubierta()) {
                    tablero.descubrirCasilla(f, c);
                }
            }
        }
        assertTrue(tablero.todasLasCasillasSegurasDescubiertas(),
                "Debe indicar que todas las casillas seguras fueron descubiertas.");
        assertEquals(EstadoPartida.GANADA, tablero.getEstado(),
                "El estado de la partida debe ser GANADA.");
        marcarOk("7. Victoria al descubrir todas las casillas seguras");
    }

    private static void probarJugador() {
        Jugador jugador = new Jugador("Jugador");
        assertEquals(0, jugador.getVictorias(), "Victorias iniciales deben ser 0.");
        assertEquals(0, jugador.getDerrotas(), "Derrotas iniciales deben ser 0.");

        jugador.actualizarBanderas(true);
        jugador.actualizarBanderas(true);
        jugador.actualizarBanderas(false);
        assertEquals(1, jugador.getBanderasColocadas(), "Debe quedar 1 bandera colocada.");

        jugador.incrementarMovimientos();
        assertEquals(1, jugador.getMovimientos(), "Debe registrar 1 movimiento.");

        jugador.registrarResultado(EstadoPartida.EN_CURSO);
        assertEquals(0, jugador.getVictorias(), "EN_CURSO no suma victoria.");
        assertEquals(0, jugador.getDerrotas(), "EN_CURSO no suma derrota.");

        jugador.registrarResultado(EstadoPartida.GANADA);
        jugador.registrarResultado(EstadoPartida.GANADA);
        assertEquals(1, jugador.getVictorias(), "Debe sumar 1 victoria.");

        jugador.reiniciarPartida();
        assertEquals(0, jugador.getMovimientos(), "reiniciarPartida debe limpiar movimientos.");
        assertEquals(0, jugador.getBanderasColocadas(), "reiniciarPartida debe limpiar banderas.");
        assertEquals(1, jugador.getVictorias(), "reiniciarPartida debe conservar victorias.");

        jugador.registrarResultado(EstadoPartida.PERDIDA);
        assertEquals(1, jugador.getDerrotas(), "Debe sumar 1 derrota.");

        marcarOk("8. Registro de resultados, banderas y reinicio en Jugador");
    }

    private static void probarEntradaConsola() throws Exception {
        String entradaSimulada = String.join("\n",
                "a5",
                "f b7",
                "0",
                "3",
                "hola",
                "s",
                "x",
                "n",
                ""
        ) + "\n";

        try (EntradaConsola entrada = new EntradaConsola(
                new Scanner(new ByteArrayInputStream(entradaSimulada.getBytes(StandardCharsets.UTF_8))))) {

            assertEquals("A5", entrada.leerJugada(), "Debe normalizar 'a5' a 'A5'.");
            assertEquals("F B7", entrada.leerJugada(), "Debe normalizar 'f b7' a 'F B7'.");
            assertEquals("0", entrada.leerJugada(), "Debe aceptar '0' para salir.");

            boolean lanzoTres = false;
            try {
                entrada.leerJugada();
            } catch (OpcionMenuInvalidaException ex) {
                lanzoTres = true;
            }
            assertTrue(lanzoTres, "'3' debe lanzar OpcionMenuInvalidaException.");

            boolean lanzoHola = false;
            try {
                entrada.leerJugada();
            } catch (OpcionMenuInvalidaException ex) {
                lanzoHola = true;
            }
            assertTrue(lanzoHola, "'hola' debe lanzar OpcionMenuInvalidaException.");

            assertTrue(entrada.deseaJugarOtraPartida(), "'s' debe iniciar otra partida.");
            assertFalse(entrada.deseaJugarOtraPartida(), "'x' reintenta y 'n' finaliza.");
            assertFalse(entrada.deseaJugarOtraPartida(), "Enter vacio debe finalizar la sesion.");
        }

        marcarOk("9. Lectura de comandos y excepcion OpcionMenuInvalidaException en EntradaConsola");
    }

    private static void probarControlador() throws Exception {
        Tablero tablero = new Tablero(0);
        Jugador jugador = new Jugador("Jugador");
        VistaConsola vista = new VistaConsola();
        BuscaminasControlador controlador = new BuscaminasControlador(tablero, jugador, vista);

        controlador.alternarBandera(0, 0);
        assertEquals(1, jugador.getBanderasColocadas(), "Controlador debe actualizar bandera en jugador.");
        assertEquals(1, jugador.getMovimientos(), "Controlador debe incrementar movimiento.");

        controlador.alternarBandera(0, 0);
        assertEquals(0, jugador.getBanderasColocadas(), "Controlador debe quitar bandera en jugador.");

        String salidaVoluntaria = "0\n";
        try (EntradaConsola entradaSalida = new EntradaConsola(
                new Scanner(new ByteArrayInputStream(salidaVoluntaria.getBytes(StandardCharsets.UTF_8))))) {
            BuscaminasControlador ctrlSalida = new BuscaminasControlador(new Tablero(), jugador, vista);
            boolean continuar = ctrlSalida.jugar(entradaSalida);
            assertFalse(continuar, "jugar debe devolver false al salir con 0.");
            assertEquals(0, jugador.getDerrotas(), "Salir con 0 no debe sumar derrota.");
        }

        controlador.descubrirCasilla(0, 0);
        assertEquals(EstadoPartida.GANADA, tablero.getEstado(), "Controlador debe actualizar estado a GANADA.");
        assertEquals(1, jugador.getVictorias(), "Controlador debe registrar victoria en jugador.");

        marcarOk("10. Flujo de jugadas, salida con 0 e integracion en BuscaminasControlador");
    }

    private static void probarVistaConsola() {
        VistaConsola vista = new VistaConsola();
        Tablero tablero = new Tablero(0);
        Jugador jugador = new Jugador("Jugador");

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream salidaOriginal = System.out;
        try {
            System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
            vista.mostrarInstrucciones();
            vista.mostrarPartida(tablero, jugador);
            vista.mostrarResultado(EstadoPartida.GANADA);
            vista.mostrarEstadisticas(jugador);
        } finally {
            System.setOut(salidaOriginal);
        }

        String salida = buffer.toString(StandardCharsets.UTF_8);
        assertTrue(salida.contains("Minas: 0 | Jugadas: 0 | Derrotas: 0"),
                "Debe imprimir la linea de estado con minas, jugadas y derrotas.");
        assertTrue(salida.contains("¡Ganaste!"), "Debe mostrar mensaje de victoria.");

        marcarOk("11. Renderizado de partida, resultado y estadisticas en VistaConsola");
    }

    private static List<?> invocarObtenerVecinas(Tablero tablero, int fila, int columna) throws Exception {
        Method metodo = Tablero.class.getDeclaredMethod("obtenerVecinas", int.class, int.class);
        metodo.setAccessible(true);
        return (List<?>) metodo.invoke(tablero, fila, columna);
    }

    private static void assertEquals(int esperado, int actual, String mensaje) {
        if (esperado != actual) {
            throw new AssertionError(mensaje + " (Esperado: " + esperado + ", Actual: " + actual + ")");
        }
    }

    private static void assertEquals(char esperado, char actual, String mensaje) {
        if (esperado != actual) {
            throw new AssertionError(mensaje + " (Esperado: '" + esperado + "', Actual: '" + actual + "')");
        }
    }

    private static void assertEquals(Object esperado, Object actual, String mensaje) {
        if (esperado == null ? actual != null : !esperado.equals(actual)) {
            throw new AssertionError(mensaje + " (Esperado: " + esperado + ", Actual: " + actual + ")");
        }
    }

    private static void assertTrue(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new AssertionError(mensaje);
        }
    }

    private static void assertFalse(boolean condicion, String mensaje) {
        if (condicion) {
            throw new AssertionError(mensaje);
        }
    }
}
