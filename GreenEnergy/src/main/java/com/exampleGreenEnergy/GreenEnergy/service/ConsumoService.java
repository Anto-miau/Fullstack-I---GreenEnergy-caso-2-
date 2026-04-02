package com.exampleGreenEnergy.GreenEnergy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.exampleGreenEnergy.GreenEnergy.model.Consumo;
import com.exampleGreenEnergy.GreenEnergy.repository.ConsumoRepository;

@Service
public class ConsumoService {

    @Autowired
    private ConsumoRepository consumoRepository;

    public List<Consumo> getConsumos() {
        return consumoRepository.obtenerConsumos();
    }

    public Consumo saveConsumo(Consumo consumo) {
        return consumoRepository.guardar(consumo);
    }
    
    public Consumo updateConsumo(Consumo consumo) {
        return consumoRepository.actualizar(consumo);
    }

    // public string para devolver mensaje
    public String deleteConsumo(Integer id) {
        consumoRepository.eliminar(id);
        return "Consumo eliminado";
    }

    public Consumo getConsumo(Integer id) {
        return consumoRepository.buscarPorId(id);
    }

    // desafíos--------------------------------------------

/*  Valor Base: Cada kWh tiene un valor de $100.
    public int valorBaseKW(Consumo consumo){
        return consumo.getKWhConsumidos() * 100;
    }
*/

    //OPCION 2: (mejor por si cambian la constante 100 a otro valor)
    
    
    private static final int VALOR_BASE = 100;

    //Primero calculas el total base (kWh × tarifa).
    public int calcularTotalBase(Consumo consumo) {
        return consumo.getKWhConsumidos() * VALOR_BASE;
    } 

    //Luego aplicas el recargo del 20% si el consumo supera los 250.
    public int recargoSobreConsumo(Consumo consumo){
        //declarare la variable total como INT para que no sea decimal
        int total = calcularTotalBase(consumo);
        if(consumo.getKWhConsumidos() > 250) {
            total = (int)(total * 1.2);
        }
        return total;
    }

    private static final int CARGO_INVIERNO = 5000;
    //Finalmente, revisas si corresponde el cargo de invierno.
    public int cargoInvierno(int total, Consumo consumo){
        if(consumo.getMes().equals("Julio") || consumo.getMes().equals("Agosto")){
            total = total + CARGO_INVIERNO;
        }
        return total;
    }

    public int totalAPagar(Consumo consumo) {
    // Primero aplicas el recargo sobre el consumo
    int totalConRecargo = recargoSobreConsumo(consumo);
    // Luego pasas ese resultado al método de cargo de invierno
    int totalFinal = cargoInvierno(totalConRecargo, consumo);
    // Devuelves el total final
    return totalFinal;  
    }

    public int getTotalAPagar(Integer id) {
    Consumo consumo = getConsumo(id); // reutilizas tu propio método
    return totalAPagar(consumo);
    }




}
