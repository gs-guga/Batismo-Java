package NivelIntermediario.List;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {

        List<String> ninjasLista = new ArrayList();
        ninjasLista.add("Naruto Uzumaki");
        ninjasLista.add("Sasuke Uchiha");
        ninjasLista.add("Sakura Haruno");

        System.out.println("Esses são os ninjas listados " + ninjasLista);

        ninjasLista.remove(0 );

        System.out.println("Esses são os ninjas listados " + ninjasLista);

        ninjasLista.set(0,"Kakashi hatake");

        System.out.println("Esses são os ninjas listados " + ninjasLista);

        System.out.println("Esses são os ninjas listados " + ninjasLista + " e essa é a quantidade de ninjas listados " + ninjasLista.size());

    }

}

