package com.exampleGreenEnergy.GreenEnergy.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exampleGreenEnergy.GreenEnergy.model.Consumo;
import com.exampleGreenEnergy.GreenEnergy.service.ConsumoService;


@RestController
@RequestMapping("api/v1/consumos")
public class ConsumoController {
    @Autowired
    private ConsumoService consumoService;

    @GetMapping
    public List<Consumo> listaConsumo(){
        return consumoService.getConsumos();
    }

    @PostMapping
    public Consumo agregarConsumo(@RequestBody Consumo consumo){
        return consumoService.saveConsumo(consumo);
    }

    @GetMapping("{id}")
    public Consumo buscarConsumo(@PathVariable Integer id){
        return consumoService.getConsumo(id);
    }

    @PutMapping("{id}")
    public Consumo actualizarConsumo(@PathVariable Integer id, @RequestBody Consumo consumo){
        return consumoService.updateConsumo(consumo);
    }

    @DeleteMapping("{id}")
    public String eliminarEquipaje(@PathVariable Integer id){
        return consumoService.deleteConsumo(id);
    }

    @GetMapping("/total/{id}")
    public int totalAPagar(@PathVariable Integer id) {
        return consumoService.getTotalAPagar(id);
    }

    



    
}
