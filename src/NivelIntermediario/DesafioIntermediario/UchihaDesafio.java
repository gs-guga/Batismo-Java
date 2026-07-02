package NivelIntermediario.DesafioIntermediario;

public class UchihaDesafio extends NinjaDesafio {
    String habilidadeEspecial = "Sharingan";

          public void mostrarhabiliadeEspecia(){
              System.out.println("Habilidade especial: " + habilidadeEspecial);
          }
    public void mostrarInformacoes(){

        System.out.println("Nome do Ninja: " + nome);
        System.out.println("idade: " + idade);
        System.out.println("missao: " + missao);
        System.out.println("nivel de dificuldade: " + nivelDeDificuldade);
        System.out.println( "statusDaMissao: " + statusDaMissao);
        System.out.println("habilidadeEspecial: " + habilidadeEspecial);
    }


}
