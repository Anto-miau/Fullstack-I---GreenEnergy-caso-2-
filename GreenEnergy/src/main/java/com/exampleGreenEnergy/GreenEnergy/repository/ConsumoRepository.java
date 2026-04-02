package com.exampleGreenEnergy.GreenEnergy.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.exampleGreenEnergy.GreenEnergy.model.Consumo;

@Repository
public class ConsumoRepository {
    private List <Consumo> listaConsumos = new ArrayList<>();

    //metodo permitir agregar, listar y eliminar productos, incluyendo nombre, precio y categoría. 

    //listar
    public List<Consumo> obtenerConsumos (){
        return listaConsumos;
    }

//-----------------------------------------------------------------------
    public Consumo buscarPorId(Integer id){
        for (Consumo consumo : listaConsumos){
            if (consumo.getId() == id){
                return consumo;
            }
        }
        return null;
    }
        
//--------------------------------------------------------------
    // Para otros casos o actividades si se pide la validacion para otros
    // metodos me sirve hacerlo separado

    //agregar
    public Consumo guardar(Consumo con){
        listaConsumos.add(con);
        return con;
    }

    /*public String restriccion(Consumo nuevoEquipaje) {
    int pesoTotal = 0;
    for (Equipaje equipaje : listaEquipajes) {
        pesoTotal += equipaje.getPeso();
    }

    if (pesoTotal + nuevoEquipaje.getPeso() > 500) {
        return "no";
    } else {
        return "chi";
    }

    }*/

//--------------------------------------------------------------------------------------
    //por si acaso

    public Consumo actualizar(Consumo con){
        for(int i = 0; i < listaConsumos.size(); i++){
            if(listaConsumos.get(i).getId() == con.getId()){
                listaConsumos.set(i,con);
                return con;   
            }
        }
        return null;
    }
//-------------------------------------------------------------------------------------------

//------------------------------------------------------------------------------------------

    public void eliminar(Integer id){
        Consumo consumo = buscarPorId(id);
        if (consumo!=null){
            listaConsumos.remove(consumo);
        }
    } 

//---------------------------------------------------------------------------------------------    


}
