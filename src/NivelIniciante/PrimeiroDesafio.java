package NivelIniciante;

public class PrimeiroDesafio {
    static void main() {

        //Ninja1
        String nomeN1 = "Jiraya";
        int idadeN1 = 54;
        String missaoN1 = "Acabar com a akatsuki";
        char nivelDaMissaoN1 = 'S';
        Boolean statusDaMissaoN1 = false;

        System.out.println("=====Status ninjas=====");
        System.out.println("\n");
        System.out.println("O nome do ninja é: " + nomeN1);
        System.out.println("Idade do niinja é: " + idadeN1);
        System.out.println("A missão do ninja é: " + missaoN1);
        System.out.println("O nivel de missão é: " + nivelDaMissaoN1);

        System.out.println("\n");

        //Ninja2
        String nomeN2 = "kakashi";
        int idadeN2 = 31;
        String missaoN2 = "Proteger o Naruto";
        char nivelDaMissaoN2 = 'S';
        Boolean statusDaMissaoN2 = true;

        System.out.println("O nome do ninja é: " + nomeN2);
        System.out.println("Idade do niinja é: " + idadeN2);
        System.out.println("A missão do ninja é: " + missaoN2);
        System.out.println("O nivel de missão é: " + nivelDaMissaoN2);

        System.out.println("\n");

        //Ninja3
        String nomeN3 = "Tsunade";
        int idadeN3 = 54;
        String missaoN3 = "Curar os feridos";
        char nivelDaMissaoN3 = 'A';
        Boolean statusDaMissaoN3 = true;

        System.out.println("O nome do ninja é: " + nomeN3);
        System.out.println("Idade do niinja é: " + idadeN3);
        System.out.println("A missão do ninja é: " + missaoN3);
        System.out.println("O nivel de missão é: " + nivelDaMissaoN3);

        System.out.println("\n");

        System.out.println("===Estimativa de suceesso da missão por idade===\n");

        if (idadeN1 < 15 ) {
            statusDaMissaoN1 = false;

        }else if (idadeN1 >= 15) {
            statusDaMissaoN1 = true;
        }

        if (statusDaMissaoN1 = true){
            System.out.println("Missão concluida pelo ninja " + nomeN1);
        } else if (statusDaMissaoN1 = false) {
            System.out.println("Missão não concluida pelo ninja " + nomeN1);
        }


        if (idadeN2 < 15 ) {
            statusDaMissaoN1 = false;

        }else if (idadeN2 >= 15) {
            statusDaMissaoN1 = true;
        }

        if (statusDaMissaoN1 = true){
            System.out.println("Missão concluida pelo ninja " + nomeN2);
        } else if (statusDaMissaoN1 = false) {
            System.out.println("Missão não concluida pelo ninja " + nomeN2);
        }

        if (idadeN3 < 15 ) {
            statusDaMissaoN1 = false;

        }else if (idadeN3 >= 15) {
            statusDaMissaoN1 = true;
        }

        if (statusDaMissaoN1 = true){
            System.out.println("Missão concluida pelo ninja " + nomeN3);
        } else if (statusDaMissaoN1 = false) {
            System.out.println("Missão não concluida pelo ninja " + nomeN3);
        }
    }

}
