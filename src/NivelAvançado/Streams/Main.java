package NivelAvançado.Streams;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {

        List<Ninjas> ninjas = new ArrayList<>();
        ninjas.add(new Ninjas("Naruto Uzumaki","Konoha",18));
        ninjas.add(new Ninjas("Sakura Haruno","Konoha",19));
        ninjas.add(new Ninjas("Sasuke Uchiha","Konoha",19));
        ninjas.add(new Ninjas("Kakashi Hatake","Konoha",40));
        ninjas.add(new Ninjas("Gaara","Areia",20));
        ninjas.add(new Ninjas("Temari","Areia",20));
        ninjas.add(new Ninjas("Shikamaru Nara","Konoha",18));
        ninjas.add(new Ninjas("Hinata hyuga","Konoha",19));

        //FILTER Filtragem
        /*
        ninjas.stream()
                .filter(ninjas1 ->  ninjas1.getVila().equals("Konoha"))
                .forEach(System.out::println); */

        //SORTED Ordenação
        /*
        ninjas.stream()
                .sorted((n1,n2) -> n1.getIdade()-n2.getIdade())
                .forEach(System.out::println);*/

        //MAP mostrar e mapear
        /*ninjas.stream()
                .map(Ninjas::getNome)
                .forEach(System.out::println); */

        //MAX Filtrar po ninja mais velho
        Ninjas ninjasMaisVelhos = ninjas.stream()
                .max((n1,n2) -> Integer.compare(n1.getIdade(), n2.getIdade()))
                .orElse(null);

        System.out.println(ninjasMaisVelhos);


    }
}
