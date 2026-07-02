package NivelIntermediario.Generics;

import java.util.ArrayList;
import java.util.List;

public class BolsaDeEquipamentos <T>{

    private List<T> listaDeEquipamentos;

   public  BolsaDeEquipamentos(){
       listaDeEquipamentos = new ArrayList<>();
   }

    public List<T> getListaDeEquipamentos() {
        return listaDeEquipamentos;
    }

    public void setListaDeEquipamentos(List<T> listaDeEquipamentos) {
        this.listaDeEquipamentos = listaDeEquipamentos;
    }

    @Override
    public String toString(){
        return "Esses são meus equipamentos " + listaDeEquipamentos.toString();
    }

    public void adicionaEquipamento(T equipamento){
        listaDeEquipamentos.add(equipamento);
    }
}
