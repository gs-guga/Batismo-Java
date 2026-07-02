package NivelAvançado;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Main {
    static void main() {

        ArrayList<Ninjas>  ninjas = new ArrayList<>();

        ninjas.add(new Ninjas("Naruto Uzumaki",17));
        ninjas.add(new Ninjas("Sakura Haruno",17));
        ninjas.add(new Ninjas("Sasuke Uchiha",17));

        // Algoritimo - 0(1) - complexidade costante
        System.out.println(ninjas.get(1));

        System.out.println("==================================");

        //Algoritimo - 0(n) - complexidade linear
        for (int i = 0; i <ninjas.size() ; i++) {
            System.out.println(ninjas.get(i));

        }

        System.out.println("==================================");

        //Algoritimo - 0(n²) - complexidade linear
        for (int i = 0; i < ninjas.size() ; i++) {
            for (int j = 0; j < ninjas.size(); j++) {
                System.out.println(ninjas.get(i) + " " + ninjas.get(j));

            }
        }
    }
}
