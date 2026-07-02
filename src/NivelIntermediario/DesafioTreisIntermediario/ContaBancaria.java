package NivelIntermediario.DesafioTreisIntermediario;

public abstract class  ContaBancaria implements Conta {

    String nomeDoUsuario;
    double saldo;

    // Construtores
    public ContaBancaria() {
    }

    public ContaBancaria(double saldo) {
        this.saldo = saldo;
    }


    //Metodos
    @Override
    public void consultarSaldo() {
        System.out.println("Saldo atual: " + saldo);
    }

    @Override
    public abstract void depositar() ;
}
