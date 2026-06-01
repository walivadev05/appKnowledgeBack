package com.livasof.appMdaWalivaBack.controller;


import com.livasof.appMdaWalivaBack.dto.RConsultaDTO;
import com.livasof.appMdaWalivaBack.model.Krecord;
import com.livasof.appMdaWalivaBack.model.RConsulta;
import com.livasof.appMdaWalivaBack.service.IRConsultaService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/rconsulta")
@RequiredArgsConstructor
public class RConsultarController {

    private final IRConsultaService service;
    private final ModelMapper mapper;

    @GetMapping
    public ResponseEntity<List<RConsultaDTO>> findAll(){
        List<RConsultaDTO> lstRConsulta =  this.service.findAll().stream().map(this::convertToDto).toList();
        return new ResponseEntity<>(lstRConsulta, HttpStatus.OK);
    }

    @GetMapping(value="/{id}")
    public ResponseEntity<RConsultaDTO> findById(@PathVariable("id") Integer id){
        RConsulta objRConsulta = this.service.findById(id);
        return new ResponseEntity<>(convertToDto(objRConsulta),HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<RConsultaDTO> save(@RequestBody RConsultaDTO rconsultaDTO){
        RConsulta objRConsulta = this.service.save(convertToEntity(rconsultaDTO));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(objRConsulta.getIdConsulta()).toUri();
        //return ResponseEntity.created(location).build();
        return new ResponseEntity<>(convertToDto(objRConsulta),HttpStatus.OK);
    }

    /*@PostMapping(value = "/guardarRconsulta")
    public ResponseEntity<RConsulta> saveRconsulta(@RequestBody RConsulta rconsulta){
        RConsulta objRConsulta = this.service.save(rconsulta);
        return new ResponseEntity<>(objRConsulta,HttpStatus.OK);
    }*/

    @PutMapping("/{id}")
    public ResponseEntity<RConsultaDTO> update(@PathVariable("id") Integer id, @RequestBody RConsultaDTO rconsultaDTO) throws Exception {
        rconsultaDTO.setIdConsulta(id);
        RConsulta objRConsulta = this.service.update(convertToEntity(rconsultaDTO),id);
        return new ResponseEntity<>(convertToDto(objRConsulta),HttpStatus.OK);
    }


    @DeleteMapping(value="/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id){
        this.service.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @GetMapping("/listaRConsultaActivas")
    public ResponseEntity<List<RConsultaDTO>> listaRConsultaActivas(){
        List<RConsultaDTO> lstRConsulta =  this.service.listaRConsultaActivas().stream().map(this::convertToDto).toList();
        return new ResponseEntity<>(lstRConsulta, HttpStatus.OK);
    }

    private RConsultaDTO convertToDto(RConsulta objRConsulta){
        return mapper.map(objRConsulta, RConsultaDTO.class);
    }

    private RConsulta convertToEntity(RConsultaDTO dto){ return mapper.map(dto, RConsulta.class); }

    //OBTENER REGISTRO DE QUERY POR TITULO
    @GetMapping(value="/busquedadQueryTitulo/{titulo}")
    public ResponseEntity<List<RConsulta>> busquedadQueryTitulo(@PathVariable("titulo") String titulo){
        List<RConsulta> lstTable =  this.service.busquedadQueryTitulo(titulo);
        return new ResponseEntity<>(lstTable, HttpStatus.OK);
    }

    //Busquedad de registro por campo y texto determinado
@GetMapping(value="/busquedadQueryPorCampo/{campo}/{filtro}")
public ResponseEntity<List<RConsulta>> busquedadQueryPorCampo(@PathVariable("campo") String campo,@PathVariable("filtro") String filtro){
    List<RConsulta> lstTable =  this.service.busquedadQueryPorCampo(campo,filtro);
    return new ResponseEntity<>(lstTable, HttpStatus.OK);
}

}
