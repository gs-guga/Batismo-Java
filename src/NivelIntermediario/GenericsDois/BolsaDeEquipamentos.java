package NivelIntermediario.GenericsDois;

import java.util.ArrayList;
import java.util.List;

public class BolsaDeEquipamentos <T>{
private List<T> listaDeEquipamentos;

   public BolsaDeEquipamentos(){
    listaDeEquipamentos = new ArrayList<>();
    }

   public void Adicionar(T equipamento) {
        listaDeEquipamentos.add(equipamento);
   }
   public void mostrar (){
       for (T equipamento : listaDeEquipamentos) {
           System.out.println(equipamento);
       }
   }

   public String toString(){
       return toString();
   }
}
