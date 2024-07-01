package com.livasof.appMdaWalivaBack.controller;


import com.livasof.appMdaWalivaBack.dto.CategoriaDTO;
import com.livasof.appMdaWalivaBack.dto.SistemaDTO;
import com.livasof.appMdaWalivaBack.model.Categoria;
import com.livasof.appMdaWalivaBack.model.Sistema;
import com.livasof.appMdaWalivaBack.service.ICategoriaService;
import com.livasof.appMdaWalivaBack.service.ISistemaService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/categoria")
@RequiredArgsConstructor
public class CategoriaController {

    private final ICategoriaService service;
    private final ModelMapper mapper;

    @GetMapping
    public ResponseEntity<List<CategoriaDTO>> findAll(){
        List<CategoriaDTO> lstCategoria =  this.service.findAll().stream().map(this::convertToDto).toList();
        return new ResponseEntity<>(lstCategoria, HttpStatus.OK);
    }

    @GetMapping(value="/{id}")
    public ResponseEntity<CategoriaDTO> findById(@PathVariable("id") Integer id){
        Categoria objCategoria = this.service.findById(id);
        return new ResponseEntity<>(convertToDto(objCategoria),HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<CategoriaDTO> save(@RequestBody CategoriaDTO categoriaDTO){
        Categoria objCategoria = this.service.save(convertToEntity(categoriaDTO));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(objCategoria.getIdCategoria()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaDTO> update(@PathVariable("id") Integer id, @RequestBody CategoriaDTO categoriaDTO) throws Exception {
        categoriaDTO.setIdCategoria(id);
        Categoria objCategoria = this.service.update(convertToEntity(categoriaDTO),id);
        return new ResponseEntity<>(convertToDto(objCategoria),HttpStatus.OK);
    }

    @DeleteMapping(value="/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id){
        this.service.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/listarCategoriaActivas")
    public ResponseEntity<List<CategoriaDTO>> listarCategoriaActivas(){
        List<CategoriaDTO> lstCategoria =  this.service.listarCategoriaActivas().stream().map(this::convertToDto).toList();
        return new ResponseEntity<>(lstCategoria, HttpStatus.OK);
    }
    private CategoriaDTO convertToDto(Categoria objCategoria){
        return mapper.map(objCategoria, CategoriaDTO.class);
    }

    private Categoria convertToEntity(CategoriaDTO dto){
        return mapper.map(dto, Categoria.class);
    }
}
