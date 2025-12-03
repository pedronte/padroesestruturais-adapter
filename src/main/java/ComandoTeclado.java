public class ComandoTeclado implements IComando {

    private String tecla;

    public ComandoTeclado(String tecla) {
        this.tecla = tecla;
    }

    @Override
    public String executar() {
        switch (tecla) {
            case "W": return "Movendo para CIMA (teclado: W)";
            case "S": return "Movendo para BAIXO (teclado: S)";
            case "A": return "Movendo para ESQUERDA (teclado: A)";
            case "D": return "Movendo para DIREITA (teclado: D)";
            default: return "Tecla inválida";
        }
    }
}