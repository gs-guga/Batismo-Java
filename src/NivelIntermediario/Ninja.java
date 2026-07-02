package NivelIntermediario;

public abstract class Ninja {

    String nome;
    int idade;
    String aldeia;
    int numeroDeMissoes;
    RankNinja rankNinja;

    public void habilidadeEspecial(){
        System.out.println("Eu sou um ninja meu nome é " + nome + " e esse é meu poder exclusivo");
    }

    public abstract void metodosDeBatalhaNinja();

    public Ninja() {
    }

    public Ninja(String nome, int idade, String aldeia) {
        this.nome = nome;
        this.idade = idade;
        this.aldeia = aldeia;
    }

    public Ninja(String nome, int idade, String aldeia, int numeroDeMissoes, RankNinja rankNinja) {
        this(nome, idade, aldeia);
        this.numeroDeMissoes = numeroDeMissoes;
        this.rankNinja = rankNinja;
    }
}
