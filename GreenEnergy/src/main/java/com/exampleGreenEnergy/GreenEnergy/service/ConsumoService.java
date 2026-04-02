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

    /*     // sacamos equipaje y colocamos string
    public String saveEquipaje(Equipaje equipaje) {
    // primero colocar o llamar a la validacion o metodo
    String resultado = equipajeRepository.restriccion(equipaje);

    if ("no".equals(resultado)) {
      // if return no en la validacion o metodo del repository,
      // retornamos un mensaje de limite.
      return "Se ha alcanzado el límite de capacidad (500 kg). No se puede registrar más equipaje.";
    }
        equipajeRepository.guardar(equipaje);
        return "Equipaje registrado correctamente.";
    }*/
    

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
}
