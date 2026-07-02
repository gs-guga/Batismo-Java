package NivelIntermediario.Queus;

import java.util.LinkedList;
import java.util.Queue;

public class Main {
    static void main() {

        Queue<String> q = new LinkedList<>();
        q.add("Sakura Haruno");
        q.add("Sasuke Uchiha");
        q.add("Naruto Uzumaki");
        q.add("Hinata Hiuga");
        System.out.println("Esses são meus ninjas " + q);
        q.poll();
        System.out.println("Depos do pool " + q);
        System.out.println("ninja no começo da fila  " + q.peek());

    }
}
