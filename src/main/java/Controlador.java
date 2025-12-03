public class Controlador {

    private IComando comando;

    public void setComando(IComando comando) {
        this.comando = comando;
    }

    public String executar() {
        return comando.executar();
    }
}