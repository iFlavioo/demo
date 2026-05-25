package com.example.demo.controller;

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

import com.example.demo.model.Proveedor;
import com.example.demo.service.ProveedorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/proveedores")
public class ProveedorController {
    @Autowired ProveedorService proveedorService;
    
    @PostMapping()
    public Proveedor crearProveedor(@Valid @RequestBody Proveedor proveedor) {
        return proveedorService.crear(proveedor);
        
    }

    @GetMapping()
    public List<Proveedor> getProveedor() {
        return proveedorService.listar();
    }
    
    @PutMapping("{id}")
    public Proveedor putProveedor(@PathVariable Long id, @RequestBody Proveedor proveedor) {
        return proveedorService.actualizar(id,proveedor);
    }

    @DeleteMapping("{id}")
    public void deleteProveedor (@PathVariable Long id) {
    proveedorService.eliminar(id);
    }
}
