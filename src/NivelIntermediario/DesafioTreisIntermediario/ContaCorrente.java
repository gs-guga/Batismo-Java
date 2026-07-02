package NivelIntermediario.DesafioTreisIntermediario;

public class ContaCorrente extends ContaBancaria{

    @Override
    public void consultarSaldo() {
        System.out.println("Saldo atual: " + saldo);
    }

    @Override
    public void depositar() {

    }

    public void depositar(double valor) {
        System.out.println("Depositar: " + valor);
        saldo += valor;
    }
}
