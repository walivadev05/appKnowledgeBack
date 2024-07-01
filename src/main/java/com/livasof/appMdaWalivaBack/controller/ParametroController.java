package com.livasof.appMdaWalivaBack.controller;


import com.livasof.appMdaWalivaBack.dto.CategoriaDTO;
import com.livasof.appMdaWalivaBack.dto.ParametroDTO;
import com.livasof.appMdaWalivaBack.dto.SistemaDTO;
import com.livasof.appMdaWalivaBack.model.Parametro;
import com.livasof.appMdaWalivaBack.model.Sistema;
import com.livasof.appMdaWalivaBack.service.IParametroService;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/parametros")
@RequiredArgsConstructor
public class ParametroController {

    private  final IParametroService parserv;
    private final ModelMapper mapper;

    @GetMapping
    public ResponseEntity<List<ParametroDTO>> findAll(){
        List<ParametroDTO> lstParam =  this.parserv.findAll().stream().map(this::convertToDto).toList();
        return new ResponseEntity<>(lstParam, HttpStatus.OK);
    }


    @GetMapping(value="/{id}")
    public ResponseEntity<ParametroDTO> findById(@PathVariable("id") Integer id){
        Parametro objParam = this.parserv.findById(id);
        return new ResponseEntity<>(convertToDto(objParam),HttpStatus.OK);
    }


    @PostMapping
    public ResponseEntity<ParametroDTO> save(@RequestBody ParametroDTO parametroDTO){
        Parametro objParametro = this.parserv.save(convertToEntity(parametroDTO));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(objParametro.getIdParametro()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ParametroDTO> update(@PathVariable("id") Integer id, @RequestBody ParametroDTO parametroDTO) throws Exception {
        parametroDTO.setIdParametro(id);
        Parametro objParametro = this.parserv.update(convertToEntity(parametroDTO),id);
        return new ResponseEntity<>(convertToDto(objParametro),HttpStatus.OK);
    }

    @GetMapping("/lstParametroPorPrefijo/{id}")
    public ResponseEntity<List<ParametroDTO>> lstParametroPorPrefijo(@PathVariable("id") Integer id){
        //List<MesaDTO> lstMesa =  this.service.findAll().stream().map(e->mapper.map(e,ParametroDTO.class)).toList();
        List<ParametroDTO> lstParam =  this.parserv.lstParametroPorPrefijo(id).stream().map(this::convertToDto).toList();
        return new ResponseEntity<>(lstParam, HttpStatus.OK);
    }

    /*
    @GetMapping("/parametroPorPrefijo/{id}")
    public ResponseEntity<ParametroDTO> parametroPorPrefijo(@PathVariable("id") Integer id){
        Parametro objParam = this.parserv.ParametroPorPrefijo(id);
        return new ResponseEntity<>(convertToDto(objParam), HttpStatus.OK);
    }*/

    @GetMapping("/listarParametroActivas")
    public ResponseEntity<List<ParametroDTO>> listarParametroActivas(){
        List<ParametroDTO> lstParametro =  this.parserv.listarParametroActivas().stream().map(this::convertToDto).toList();
        return new ResponseEntity<>(lstParametro, HttpStatus.OK);
    }


    private ParametroDTO convertToDto(Parametro objParam){
        return mapper.map(objParam, ParametroDTO.class);
    }

    private Parametro convertToEntity(ParametroDTO dto){
        return mapper.map(dto, Parametro.class);
    }



}
