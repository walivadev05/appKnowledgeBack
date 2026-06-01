package com.livasof.appMdaWalivaBack.controller;

import com.livasof.appMdaWalivaBack.dto.NotaDTO;
import com.livasof.appMdaWalivaBack.dto.NotaDTO;
import com.livasof.appMdaWalivaBack.model.Nota;
import com.livasof.appMdaWalivaBack.service.INotaService;
import com.livasof.appMdaWalivaBack.service.INotaService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/nota")
@RequiredArgsConstructor
public class NotaController {
    private final INotaService service;
    private final ModelMapper mapper;

    @GetMapping
    public ResponseEntity<List<NotaDTO>> findAll(){
        List<NotaDTO> lstNota =  this.service.findAll().stream().map(this::convertToDto).toList();
        return new ResponseEntity<>(lstNota, HttpStatus.OK);
    }

    @GetMapping(value="/{id}")
    public ResponseEntity<NotaDTO> findById(@PathVariable("id") Integer id){
        Nota objNota = this.service.findById(id);
        return new ResponseEntity<>(convertToDto(objNota),HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<NotaDTO> save(@RequestBody NotaDTO NotaDTO){
        Nota objNota = this.service.save(convertToEntity(NotaDTO));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(objNota.getIdNota()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<NotaDTO> update(@PathVariable("id") Integer id, @RequestBody NotaDTO NotaDTO) throws Exception {
        NotaDTO.setIdNota(id);
        Nota objNota = this.service.update(convertToEntity(NotaDTO),id);
        return new ResponseEntity<>(convertToDto(objNota),HttpStatus.OK);
    }


    @DeleteMapping(value="/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id){
        this.service.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @PutMapping("/deshabilitarNotaPorKrecord/{idNota}/{ticket}")
    public ResponseEntity<Void> deshabilitarNotaPorKrecord(@PathVariable("idNota") Integer idNota,@PathVariable("ticket") String ticket){
        this.service.deshabilitarNotaPorKrecord(idNota,ticket);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @GetMapping("/listarNotasActivasPorKrecord/{idKrecord}")
    public ResponseEntity<List<NotaDTO>> listarNotasActivasPorKrecord(@PathVariable("idKrecord") Integer idKrecord){
        List<NotaDTO> lstNota =  this.service.listarNotasActivasPorKrecord(idKrecord).stream().map(this::convertToDto).toList();
        return new ResponseEntity<>(lstNota, HttpStatus.OK);
    }

  //Obtener Notas de Monitoreo
    @GetMapping("/obtenerNotasMonitoreo/{idKrecord}")
    public ResponseEntity<List<NotaDTO>> obtenerNotasMonitoreo(@PathVariable("idKrecord") Integer idKrecord){
        List<NotaDTO> lstNota =  this.service.obtenerNotasMonitoreo(idKrecord).stream().map(this::convertToDto).toList();
        return new ResponseEntity<>(lstNota, HttpStatus.OK);
    }

    private NotaDTO convertToDto(Nota objNota){
        return mapper.map(objNota, NotaDTO.class);
    }

    private Nota convertToEntity(NotaDTO dto){
        return mapper.map(dto, Nota.class);
    }

}
