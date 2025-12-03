public class ComandoAdapter implements IComando {

    private ComandoJoystick joystick;

    public ComandoAdapter(ComandoJoystick joystick) {
        this.joystick = joystick;
    }

    @Override
    public String executar() {
        switch (joystick.mover()) {
            case "UP": return "Movendo para CIMA (joystick: UP)";
            case "DOWN": return "Movendo para BAIXO (joystick: DOWN)";
            case "LEFT": return "Movendo para ESQUERDA (joystick: LEFT)";
            case "RIGHT": return "Movendo para DIREITA (joystick: RIGHT)";
            default: return "Comando inválido";
        }
    }
}