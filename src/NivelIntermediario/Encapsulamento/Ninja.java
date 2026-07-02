package NivelIntermediario.Encapsulamento;

 abstract public class Ninja {
     private String nome;
     private int idade;
     private Double altura;
     private String Aldeia;

     public Ninja() {
     }

     public Ninja(String nome, int idade, Double altura, String aldeia) {
         this.nome = nome;
         this.idade = idade;
         this.altura = altura;
         Aldeia = aldeia;
     }

     public String getNome() {
         return nome;
     }

     public void setNome(String nome) {
         this.nome = nome;
     }

     public int getIdade() {
         return idade;
     }

     public void setIdade(int idade) {
         this.idade = idade;
     }

     public Double getAltura() {
         return altura;
     }

     public void setAltura(Double altura) {
         this.altura = altura;
     }

     public String getAldeia() {
         return Aldeia;
     }

     public void setAldeia(String aldeia) {
         Aldeia = aldeia;
     }
 }
