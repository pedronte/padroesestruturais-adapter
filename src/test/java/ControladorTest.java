import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ControladorTest {

    @Test
    void deveExecutarComandoTecladoDireto() {
        IComando comando = new ComandoTeclado("W");
        Controlador controlador = new Controlador();
        controlador.setComando(comando);

        assertEquals("Movendo para CIMA (teclado: W)", controlador.executar());
    }

    @Test
    void deveExecutarComandoJoystickAdaptado() {
        ComandoJoystick joystick = new ComandoJoystick("UP");
        IComando comando = new ComandoAdapter(joystick);

        Controlador controlador = new Controlador();
        controlador.setComando(comando);

        assertEquals("Movendo para CIMA (joystick: UP)", controlador.executar());
    }
}