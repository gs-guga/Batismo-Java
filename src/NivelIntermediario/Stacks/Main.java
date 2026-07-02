package NivelIntermediario.Stacks;

import java.util.Stack;

public class Main {
    static void main() {
       Stack<String> ninjaStack = new Stack<>();
       ninjaStack.add("Kakashi hatake");
       ninjaStack.push("Sasuke Uchiha");
       ninjaStack.push("Naruto Uzumaki");
       ninjaStack.push("Sakura Haruno");
       System.out.println("Esses são meus ninjas " + ninjaStack);
       ninjaStack.pop();
       System.out.println("Esses são meus ninjas atualizados com pop " + ninjaStack);
       System.out.println("Esses é meu ninja do topo " + ninjaStack.peek());
       System.out.println("Essa é a minha quantidade de ninjas  " + ninjaStack.size());

    }
}