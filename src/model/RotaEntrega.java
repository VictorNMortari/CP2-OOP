package model;

public class RotaEntrega {

    private Pacote pacote;
    private Veiculo veiculo;

    public RotaEntrega(Pacote pacote, Veiculo veiculo) {
        this.pacote = pacote;
        this.veiculo = veiculo;
    }

    public void iniciarEntrega() {
        pacote.atualizarStatus("Em Transporte");

        System.out.println("Pacote " + pacote.getCodigo() +
                " enviado no veículo " +
                veiculo.getTipo() +
                " - Placa: " +
                veiculo.getPlaca());
    }
}