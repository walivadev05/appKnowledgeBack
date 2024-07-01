package com.livasof.appMdaWalivaBack.controller;

import com.livasof.appMdaWalivaBack.dto.RConsultaDTO;
import com.livasof.appMdaWalivaBack.dto.SistemaDTO;
import com.livasof.appMdaWalivaBack.model.Sistema;
import com.livasof.appMdaWalivaBack.service.IKrecordService;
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
@RequestMapping("/sistema")
@RequiredArgsConstructor
public class SistemaController {

    private final ISistemaService service;
    private final ModelMapper mapper;

    @GetMapping
    public ResponseEntity<List<SistemaDTO>> findAll(){
        List<SistemaDTO> lstSistema =  this.service.findAll().stream().map(this::convertToDto).toList();
        return new ResponseEntity<>(lstSistema, HttpStatus.OK);
    }

    @GetMapping(value="/{id}")
    public ResponseEntity<SistemaDTO> findById(@PathVariable("id") Integer id){
        Sistema objSistema = this.service.findById(id);
        return new ResponseEntity<>(convertToDto(objSistema),HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<SistemaDTO> save(@RequestBody SistemaDTO sistemaDTO){
        Sistema objSistema = this.service.save(convertToEntity(sistemaDTO));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(objSistema.getIdSistema()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<SistemaDTO> update(@PathVariable("id") Integer id, @RequestBody SistemaDTO sistemaDTO) throws Exception {
        sistemaDTO.setIdSistema(id);
        Sistema objSistema = this.service.update(convertToEntity(sistemaDTO),id);
        return new ResponseEntity<>(convertToDto(objSistema),HttpStatus.OK);
    }


    @DeleteMapping(value="/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id){
        this.service.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @GetMapping("/listarSistemaActivas")
    public ResponseEntity<List<SistemaDTO>> listarSistemaActivas(){
        List<SistemaDTO> lstSistema =  this.service.listarSistemaActivas().stream().map(this::convertToDto).toList();
        return new ResponseEntity<>(lstSistema, HttpStatus.OK);
    }
    private SistemaDTO convertToDto(Sistema objSistema){
        return mapper.map(objSistema, SistemaDTO.class);
    }

    private Sistema convertToEntity(SistemaDTO dto){
        return mapper.map(dto, Sistema.class);
    }


}
