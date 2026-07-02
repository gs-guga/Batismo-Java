package NivelIniciante;

import java.util.Scanner;

public class SegundoDesafio {
    static void main() {

        Scanner scanner = new Scanner(System.in);


        // menu principal

        int opcao = 0;
        int ninjasCadastrados = 0;
        int NUM_MAX = 10;

        //Arrays
        String[] ninjas = new String[NUM_MAX];


        while (opcao != 3) {
            System.out.println("=======CADASTRO-DE-NINJAS========");
            System.out.println("Tecle 1 para cadastrar o ninja");
            System.out.println("Tecle 2 para listar o ninja");
            System.out.println("Tecle 3 para sair do programa");
            System.out.print("Escolha sua opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();


            switch (opcao){
                case 1:
                    if (ninjasCadastrados < NUM_MAX){
                        System.out.print("Digite o nome do ninja: ");
                        String nomeNinja = scanner.nextLine();
                        ninjas[ninjasCadastrados] = nomeNinja;
                        ninjasCadastrados++;
                        System.out.println("Ninjas cadastrados com sucesso!");
                        
                    }else {
                        System.out.println("Numero de cadastro ninjas atingiu o seu maximo ");

                    }

                    break;

                case 2:
                    if (ninjasCadastrados == 0){
                        System.out.println("Nenhum ninja foi encontrado!");
                    } else {
                        System.out.println("=====NINJAS CADASTRADOS========");
                        for (int i = 0; i < ninjas.length; i++)
                            System.out.println(ninjas[i]);
                    }

                    break;

                    case 3:
                        System.out.println("Saindo do programa");

                        break;

                        default:
                            System.out.println("Essa opção não é valida !");

                            break;
            }


        }








    }
}
