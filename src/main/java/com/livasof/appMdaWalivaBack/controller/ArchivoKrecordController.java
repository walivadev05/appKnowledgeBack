package com.livasof.appMdaWalivaBack.controller;


import com.livasof.appMdaWalivaBack.dto.ArchivoKrecordDTO;
import com.livasof.appMdaWalivaBack.model.ArchivoKrecord;
import com.livasof.appMdaWalivaBack.model.Krecord;
import com.livasof.appMdaWalivaBack.model.Nota;
import com.livasof.appMdaWalivaBack.model.RConsulta;
import com.livasof.appMdaWalivaBack.service.IArchivoKrecordService;
import com.livasof.appMdaWalivaBack.service.IArchivoKrecordService;
import com.livasof.appMdaWalivaBack.service.IStorageService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/archivo")
@RequiredArgsConstructor
public class ArchivoKrecordController {

    private final IArchivoKrecordService service;
    private final IStorageService storageService;
    private final HttpServletRequest requestHttp;
    private final ModelMapper mapper;

    @GetMapping
    public ResponseEntity<List<ArchivoKrecordDTO>> findAll(){
        List<ArchivoKrecordDTO> lstArchivo =  this.service.findAll().stream().map(this::convertToDto).toList();
        return new ResponseEntity<>(lstArchivo, HttpStatus.OK);
    }

    @GetMapping(value="/{id}")
    public ResponseEntity<ArchivoKrecordDTO> findById(@PathVariable("id") Integer id){
        ArchivoKrecord objArchivo = this.service.findById(id);
        return new ResponseEntity<>(convertToDto(objArchivo),HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ArchivoKrecordDTO> save(@RequestBody ArchivoKrecordDTO archivoKrecordDTO){
        ArchivoKrecord objArchivo = this.service.save(convertToEntity(archivoKrecordDTO));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(objArchivo.getIdArchivoKrec()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PostMapping(value = "/guardarArchivo", consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public String guardarArchivo(@RequestPart("krecord") Krecord ObjKrecord,@RequestPart("files") List<MultipartFile> files ) throws IOException {

        //  Registramos listado de archivo enviado del front en una ubicacion especifica
        List<ArchivoKrecord> listArch = new ArrayList<>();
        for (MultipartFile file: files){
            ArchivoKrecord arch = new ArchivoKrecord();
            String path = storageService.store(file);
            String host = requestHttp.getRequestURL().toString().replace(requestHttp.getRequestURI(),"");
            String url = ServletUriComponentsBuilder
                    .fromHttpUrl(host)
                    .path("/knowledge/descargar/")
                    .path(path)
                    .toUriString();
            arch.setTipoArchivo(2);
            arch.setKrecord(ObjKrecord);
            arch.setNombreArchivo(path);
            arch.setUrl(url);
            arch.setEstadoreg(true);
            ArchivoKrecord objArchivo = this.service.save(arch);
        }
        return "Archivos Registrado!!!";
    }


    @PutMapping("/{id}")
    public ResponseEntity<ArchivoKrecordDTO> update(@PathVariable("id") Integer id, @RequestBody ArchivoKrecordDTO archivoKrecordDTO) throws Exception {
        archivoKrecordDTO.setIdArchivoKrec(id);
        ArchivoKrecord objArchivo = this.service.update(convertToEntity(archivoKrecordDTO),id);
        return new ResponseEntity<>(convertToDto(objArchivo),HttpStatus.OK);
    }


    @DeleteMapping(value="/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id){
        this.service.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @PutMapping("/deshabilitarArchivo/{id}")
    public ResponseEntity<Void> deshabilitarArchivo(@PathVariable("id") Integer idArchivo){
        this.service.deshabilitarArchivo(idArchivo);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @GetMapping("/listarArchivosActivosPorKrecord/{idKrecord}")
    public ResponseEntity<List<ArchivoKrecordDTO>> listarArchivosActivosPorKrecord(@PathVariable("idKrecord") Integer idKrecord){
        List<ArchivoKrecordDTO> lstArchivo =  this.service.listarArchivosActivosPorKrecord(idKrecord).stream().map(this::convertToDto).toList();
        return new ResponseEntity<>(lstArchivo, HttpStatus.OK);
    }


    private ArchivoKrecordDTO convertToDto(ArchivoKrecord objArchivoKrecord){
        return mapper.map(objArchivoKrecord, ArchivoKrecordDTO.class);
    }

    private ArchivoKrecord convertToEntity(ArchivoKrecordDTO dto){
        return mapper.map(dto, ArchivoKrecord.class);
    }



}
