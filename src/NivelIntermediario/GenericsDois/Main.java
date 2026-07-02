package NivelIntermediario.GenericsDois;

public class Main {
    static void main() {

        BolsaDeEquipamentos<Object> bolsaDeEquipamentos = new BolsaDeEquipamentos<>();
        bolsaDeEquipamentos.Adicionar(new Kunai("Kunai de ferro"));
        bolsaDeEquipamentos.Adicionar(new Shuriken("Shuriken de agua"));
        bolsaDeEquipamentos.Adicionar(new Pergaminho("Pergaminho doido"));
        System.out.println("Lista de equipamentos:");
        bolsaDeEquipamentos.mostrar();


    }
}
