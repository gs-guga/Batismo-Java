package NivelIntermediario.Encapsulamento;

public class Main {
    static void main() {
        Uzumaki uzumaki = new Uzumaki("Naruto",18,1.60,"Aldeia da folha");
        System.out.println(uzumaki.getNome());
        uzumaki.setNome("Naruto Uzumaki");
        System.out.println("Esse é meu nome alterado " + uzumaki.getNome());

    }

}
