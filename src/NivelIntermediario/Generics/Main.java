package NivelIntermediario.Generics;

public class Main {
    static void main() {

        Equipamentos kunai = new Equipamentos("Kunai de ferro");
        Equipamentos shuriken = new Equipamentos("Shuriken");
        Equipamentos pergaminho = new Equipamentos("Pergaminho");

        BolsaDeEquipamentos<Equipamentos> bolsaDeEquipamentos = new BolsaDeEquipamentos<>();
        bolsaDeEquipamentos.adicionaEquipamento(kunai);
        bolsaDeEquipamentos.adicionaEquipamento(shuriken);
        bolsaDeEquipamentos.adicionaEquipamento(pergaminho);
        System.out.println(bolsaDeEquipamentos.toString());
    }
}
