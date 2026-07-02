package NivelIntermediario.DesafioDoisIntermediario;

public class Main {
    static void main() {

        NinjaBasico Sakura = new NinjaBasico("Sakura Haruno",12,"Curar");
        Sakura.mostrarInformacoes();
        Sakura.executarHabilidades();

        NinjaAvancado Madarah = new NinjaAvancado("Madarah",40,"Susano","Matar figurante");
        Madarah.mostrarInformacoes();
        Madarah.executarHabilidades();
    }
}
