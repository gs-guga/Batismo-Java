package NivelIntermediario.DesafioDoisIntermediario;

public class NinjaBasico implements Ninja {


    String nome;
    int idade;
    String habilidade;

    public void mostrarInformacoes() {
        System.out.println("Nome do Ninja Basico: " + nome + "\nIdade: " + idade );
    }

    public void executarHabilidades() {
        System.out.println("Habilidade do Ninja Basico: " + habilidade + "\n");
    }

    public NinjaBasico(String nome, int idade, String habilidade) {
        this.nome = nome;
        this.idade = idade;
        this.habilidade = habilidade;
    }
}
