package NivelIntermediario.DesafioQuatro;

import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        LinkedList<Ninja> ninjas = new LinkedList<>();

        ninjas.add(new Ninja("Naruto Uzumaki", 16, "Vila da Folha"));
        ninjas.add(new Ninja("Sasuke Uchiha", 17, "Vila da Folha"));
        ninjas.add(new Ninja("Sakura Haruno", 17, "Vila da Folha"));
        ninjas.add(new Ninja("Kakashi Hatake", 30, "Vila da Folha"));
        ninjas.add(new Ninja("Hinata Hyuga", 17, "Vila da Folha"));
        ninjas.add(new Ninja("Gaara da Areia", 17, "Vila da Areia"));
        ninjas.add(new Ninja("Orochimaru", 45, "Renegado"));

        int opcao;

        do {
            System.out.println("++++++ Lista de Ninjas ++++++");
            System.out.println("1- Listar Ninjas.");
            System.out.println("2- Remover o primeiro Ninja da lista.");
            System.out.println("3- Adicionar Ninja.");
            System.out.println("4- Procurar Ninja por índice.");
            System.out.println("5- Sair do programa.");
            System.out.print("Digite sua escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    int index = 0;
                    for (Ninja n : ninjas) {
                        System.out.println("Id: " + index +
                                " | Nome: " + n.getNome() +
                                " | Idade: " + n.getIdade() +
                                " | Vila: " + n.getVila());
                        index++;
                    }
                    break;

                case 2:
                    if (!ninjas.isEmpty()) {
                        ninjas.removeFirst();
                        System.out.println("Removendo... lista atualizada!");
                    } else {
                        System.out.println("A lista está vazia!");
                    }
                    break;

                case 3:
                    System.out.println("Digite valores para adicionar.");

                    System.out.print("Digite o nome: ");
                    String nomeninja = scanner.nextLine();

                    System.out.print("Digite a idade: ");
                    int idadeninja = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Digite a vila: ");
                    String vilaninja = scanner.nextLine();

                    Ninja novoNinja = new Ninja(nomeninja, idadeninja, vilaninja);
                    ninjas.addFirst(novoNinja);
                    System.out.println("Ninja adicionado!");
                    break;

                case 4:
                    System.out.print("Digite o índice do ninja que deseja procurar: ");
                    int indexProcurado = scanner.nextInt();

                    if (indexProcurado >= 0 && indexProcurado < ninjas.size()) {
                        Ninja n = ninjas.get(indexProcurado);
                        System.out.println("Index: " + indexProcurado +
                                " | Nome: " + n.getNome() +
                                " | Idade: " + n.getIdade() +
                                " | Vila: " + n.getVila());
                    } else {
                        System.out.println("Index inválido!");
                    }
                    break;

                case 5:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 5);

        scanner.close();
    }
}
