package NivelIntermediario.DesafioTreisIntermediario;

public class Main {
    static void main() {


        ContaCorrente contaCorrente = new ContaCorrente();

        contaCorrente.nomeDoUsuario = "Pedro";

        // valor originaL
        contaCorrente.consultarSaldo();

        // valor atual
        contaCorrente.depositar(500);
        contaCorrente.consultarSaldo();

    }
}
