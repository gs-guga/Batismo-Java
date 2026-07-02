package NivelIntermediario;

public class Uchiha extends Ninja implements ShariganInterface{

    public  void metodosDeBatalhaNinja(){
        System.out.println("Seu metodo de batalha é mais na calculista");
    }



    public void habilidadeEspecial(){
        System.out.println("Eu sou um ninja meu nome é " + nome + " e esse é meu poder uchiha, tenho " + numeroDeMissoes + " de missoes concluidas e sou um " + rankNinja);
    }


    public Uchiha() {
        super();
    }

    public Uchiha(String nome, int idade, String aldeia) {
        super(nome, idade, aldeia);
    }

    public Uchiha(String nome, int idade, String aldeia, int numeroDeMissoes, RankNinja rankNinja) {
        super(nome, idade, aldeia, numeroDeMissoes, rankNinja);
    }

    @Override
    public void AtivarSharigan() {
        System.out.println("meu nome é " + nome + " e eu ativei meu sahringan");
    }
}
