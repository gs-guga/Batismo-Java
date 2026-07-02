package NivelIntermediario;

public class Main {
    static void main() {

        // Atributos
        Uchiha sasuke = new Uchiha();
        sasuke.nome = "Sasuke";
        sasuke.aldeia = "folha";
        sasuke.idade = 20;
        sasuke.habilidadeEspecial();
        sasuke.metodosDeBatalhaNinja();

        Uzumaki naruto = new Uzumaki();
        naruto.nome = "Naruto";
        naruto.aldeia = "folha";
        naruto.idade = 19;
        naruto.AtivarModoSabio();
        naruto.metodosDeBatalhaNinja();

        Saradah saradah = new Saradah();
        saradah.nome = "Sarada";
        saradah.aldeia = "folha";
        saradah.idade = 10;
        saradah.poderExclusivo();
        saradah.poderExclusivo2();
        saradah.metodosDeBatalhaNinja();

        Uchiha itachi = new Uchiha("itachi",26,"Folha");
        itachi.metodosDeBatalhaNinja();
        itachi.habilidadeEspecial();

        Hatake kakashi = new Hatake("kakashi",27,"Folha");
        kakashi.AtivarSharigan();
        kakashi.metodosDeBatalhaNinja();
        kakashi.NinjaDaAnbu();

        Uchiha madara = new Uchiha("Madara",45,"Folha",30,RankNinja.KAGE);
        madara.metodosDeBatalhaNinja();
        madara.habilidadeEspecial();

        NinjaRecords ninjaRecords = new NinjaRecords("413465",21);
        ninjaRecords.mostrarCPF();
        ninjaRecords.mostrarID();
        System.out.println("Esse é meu cpf " + ninjaRecords.mostrarCPF() + " E esse é meu id " + ninjaRecords.mostrarID());



    }
}
