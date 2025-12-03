public class ComandoJoystick {

    private String direcao;

    public ComandoJoystick(String direcao) {
        this.direcao = direcao;
    }

    public String mover() {
        return direcao;
    }
}