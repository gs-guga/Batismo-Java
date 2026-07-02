package NivelIntermediario.DesafioDoisIntermediario;

public class NinjaAvancado implements Ninja {

    String nome;
    int idade;
    String habilidade;
    String especialidade;

    public void mostrarInformacoes(){
        System.out.println("Nome do Ninja Avançado: " + nome + "\nIdade: " + idade );
    }

    public void executarHabilidades() {
        System.out.println("Habilidade do Ninja Avançado: " + habilidade + " minhaa especialidade é  " + especialidade );
    }

    public NinjaAvancado(String nome, int idade, String habilidade,  String especialidade) {
        this.nome = nome;
        this.idade = idade;
        this.habilidade = habilidade;
        this.especialidade = especialidade;
    }
}
