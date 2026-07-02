package NivelIntermediario;

public class Hatake extends Ninja implements ShariganInterface, AnbuInferface {


    public Hatake() {
        super();
    }

    public Hatake(String nome, int idade, String aldeia) {
        super(nome, idade, aldeia);
    }


    public  void metodosDeBatalhaNinja(){
        System.out.println("Hatake metodosDeBatalhaNinja");
    }

    @Override
    public void AtivarSharigan() {
        System.out.println("meu nome é " + nome + " e eu ativei meu sahringan");
    }

    @Override
    public void NinjaDaAnbu() {
        System.out.println("eu sou o " + nome + " e eu sou Ninja DaAnbu");
    }
}
