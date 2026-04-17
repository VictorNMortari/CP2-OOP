import model.Caminhao;
import model.Moto;
import model.Pacote;
import model.RotaEntrega;

public class Main {

    public static void main(String[] args) {

        Caminhao caminhao = new Caminhao("ABC1234", 5000, 6);
        Pacote pacote1 = new Pacote("BR999", 10.5);

        RotaEntrega rota1 = new RotaEntrega(pacote1, caminhao);
        rota1.iniciarEntrega();

        Moto moto = new Moto("XYZ9876", 30, true);
        Pacote pacote2 = new Pacote("SP123", 2.0);

        RotaEntrega rota2 = new RotaEntrega(pacote2, moto);
        rota2.iniciarEntrega();
    }
}