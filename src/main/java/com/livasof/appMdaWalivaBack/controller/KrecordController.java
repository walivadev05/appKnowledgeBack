package com.livasof.appMdaWalivaBack.controller;


import com.livasof.appMdaWalivaBack.model.ArchivoKrecord;
import com.livasof.appMdaWalivaBack.model.Kpicture;
import com.livasof.appMdaWalivaBack.model.Krecord;
import com.livasof.appMdaWalivaBack.model.RConsulta;
import com.livasof.appMdaWalivaBack.service.IKpictureService;
import com.livasof.appMdaWalivaBack.service.IKrecordService;
import com.livasof.appMdaWalivaBack.service.IRConsultaService;
import com.livasof.appMdaWalivaBack.service.IStorageService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/knowledge")
@RequiredArgsConstructor
public class KrecordController {

    private final IKrecordService service;
    private final IKpictureService picService;
    private final IStorageService storageService;
    private final IRConsultaService rconsultaService;
    private final HttpServletRequest requestHttp;

    @GetMapping
    public ResponseEntity<List<Krecord>> findAll(){
        List<Krecord> lstTable =  this.service.findAll();
        return new ResponseEntity<>(lstTable, HttpStatus.OK);
    }

    @GetMapping(value="/{id}")
    public ResponseEntity<Krecord> findById(@PathVariable("id") Integer id){
        Krecord obj = this.service.findById(id);
        return new ResponseEntity<>(obj,HttpStatus.OK);
    }

    @GetMapping(value="/obtenerPorTicket/{ticket}")
    public ResponseEntity<Krecord> obtenerPorTicket(@PathVariable("ticket") String ticket){
        Krecord obj = this.service.obtenerPorTicket(ticket);
        return new ResponseEntity<>(obj,HttpStatus.OK);
    }

    @GetMapping(value="/obtenerConocimientoPorIdKrecord/{idKrecord}")
    public ResponseEntity<Krecord> obtenerConocimientoPorIdKrecord(@PathVariable("idKrecord") Integer idKrecord){
        Krecord obj = this.service.obtenerConocimientoPorIdKrecord(idKrecord);
        return new ResponseEntity<>(obj,HttpStatus.OK);
    }



    @PostMapping
    public ResponseEntity<Krecord> save(@RequestBody Krecord krecord){
        Krecord obj = this.service.save(krecord);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(obj.getIdKrecord()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Krecord> update(@PathVariable("id") Integer id, @RequestBody Krecord krecord) throws Exception {
        //Integer idconsulta = 0 ;
        krecord.setIdKrecord(id);
        //krecord.getRConsulta().setIdConsulta(idconsulta);
        //RConsulta objRConsulta = this.rconsultaService.update(krecord.getRConsulta(),idconsulta);
        Krecord obj = this.service.update(krecord,id);
        return new ResponseEntity<>(obj,HttpStatus.OK);
    }


    @DeleteMapping(value="/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id){
        this.service.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @PostMapping(value = "/guardarkrecord", consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public Krecord guardarkrecord(@RequestPart("krecord") Krecord ObjKnow,@RequestPart("files") List<MultipartFile> files ) throws IOException {

        //Inicializamos la tabla principal krecord a insertar
        Krecord know = ObjKnow;

//        Registramos listado de archivo enviado del front en una ubicacion especifica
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
            if(Objects.equals(know.getNombreArchivo(), path)){
                arch.setIndiceArchivo(1);
                arch.setTipoArchivo(1);
            }else {
                arch.setIndiceArchivo(1);
                arch.setTipoArchivo(2);
            }
            arch.setNombreArchivo(path);
            arch.setUrl(url);
            arch.setEstadoreg(true);
            listArch.add(arch);
        }

        //Registramos en la tabla consulta de consultas - query,
        //ejemplo cuando quieres registrar en una tabla dependiente,antes de
        //insertar en la tabla principal.
        RConsulta rc = new RConsulta();
        rc.setTitulo(know.getRConsulta().getTitulo());
        rc.setPrevquery(know.getRConsulta().getPrevquery());
        rc.setPrimquery(know.getRConsulta().getPrimquery());
        rc.setEstadoreg(true);
        rc.setParametro(know.getRConsulta().getParametro());

        //Registramos en la tabla de conocimiento krecord.
        know.setRConsulta(rconsultaService.save(rc));
        know.setListArchivoKrecord(listArch);
        return this.service.save(know);
    }



    //VERSION 2  DE GUARDAR
//    @PostMapping(value = "/guardarkrecord", consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
//    public Krecord guardarkrecord(@RequestPart("krecord") Krecord ObjKnow,@RequestPart("files") List<MultipartFile> files ) throws IOException {
//
////        Agregamos la imagen en base como byte
////
////        Kpicture ar = new Kpicture();
////        List<Kpicture> listImg = new ArrayList<>();
////        //Registramos la imagen en base de datos.
////        ar.setFilename(file.getOriginalFilename());
////        ar.setValue(file.getBytes());
////        ar.setFiletype(file.getContentType());
////        listImg.add(ar);
//
//        //Inicializamos la tabla principal krecord a insertar
//        Krecord know = ObjKnow;
//
//        //Registramos listado de archivo enviado del front en una ubicacion especifica
//        List<ArchivoKrecord> listArch = new ArrayList<>();
//        for (MultipartFile file: files){
//            ArchivoKrecord arch = new ArchivoKrecord();
//            String path = storageService.store(file);
//            String host = requestHttp.getRequestURL().toString().replace(requestHttp.getRequestURI(),"");
//            String url = ServletUriComponentsBuilder
//                    .fromHttpUrl(host)
//                    .path("/knowledge/descargar/")
//                    .path(path)
//                    .toUriString();
//            arch.setIndiceArchivo(1);
//            arch.setTipoArchivo(1);
//            arch.setNombreArchivo(path);
//            arch.setUrl(url);
//            arch.setEstadoreg(true);
//            listArch.add(arch);
//        }
//
//        //Registramos en la tabla consulta de consultas - query,
//        //ejemplo cuando quieres registrar en una tabla dependiente,antes de
//        //insertar en la tabla principal.
//        RConsulta rc = new RConsulta();
//        rc.setTitulo(know.getRConsulta().getTitulo());
//        rc.setPrevquery(know.getRConsulta().getPrevquery());
//        rc.setPrimquery(know.getRConsulta().getPrimquery());
//        rc.setEstadoreg(true);
//        rc.setParametro(know.getRConsulta().getParametro());
//
//        //Registramos en la tabla de conocimiento krecord.
//        know.setRConsulta(rconsultaService.save(rc));
//        know.setListArchivoKrecord(listArch);
//        return this.service.save(know);
//    }

//VERSION 1  DE GUARDAR
//    @PostMapping(value = "/guardarkrecord", consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
//    public Krecord guardarkrecord(@RequestPart("krecord") Krecord knowBlob,@RequestPart("file") MultipartFile file,@RequestPart("file2") MultipartFile file2 ) throws IOException {
//        int rpta = 0;
//        Kpicture ar = new Kpicture();
//        List<Kpicture> listImg = new ArrayList<>();
//
//        //Registramos la imagen en base de datos.
//        ar.setFilename(file.getOriginalFilename());
//        ar.setValue(file.getBytes());
//        ar.setFiletype(file.getContentType());
//        listImg.add(ar);
//
//        //Registramos el archivo word adjunto en una ubicacion especifica
//        String path = storageService.store(file2);
//        String host = requestHttp.getRequestURL().toString().replace(requestHttp.getRequestURI(),"");
//        String url = ServletUriComponentsBuilder
//                .fromHttpUrl(host)
//                .path("/knowledge/descargar/")
//                .path(path)
//                .toUriString();
//        //Registramos en la tabla consulta de consultas - query
//        RConsulta rc = new RConsulta();
//        rc.setTitulo(knowBlob.getRConsulta().getTitulo());
//        rc.setPrevquery(knowBlob.getRConsulta().getPrevquery());
//        rc.setPrimquery(knowBlob.getRConsulta().getPrimquery());
//        rc.setEstadoreg(true);
//        rc.setParametro(knowBlob.getRConsulta().getParametro());
//
//        //Registramos en la tabla de conocimiento krecord.
//        Krecord know = knowBlob;
////        know.setListKpicture(listImg);
////        know.setNombreArchivo(path);
////        know.setUrl(url);
//        know.setRConsulta(rconsultaService.save(rc));
//        return this.service.save(know);
//    }


    @GetMapping(value = "/listarImagenesPorKrecordByte1/{idKnow}",consumes = {MediaType.ALL_VALUE}, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<byte[]>> listarImagenesPorKrecordByte1(@PathVariable("idKnow") Integer idKnow) throws IOException {

        List<byte[]> lstImgbytes = new ArrayList<>();
        List<Kpicture> lstImagenes = new ArrayList<>();
        lstImagenes = this.picService.listarImagenesPorKrecord(idKnow);
        lstImagenes.forEach( lik ->{
            byte[] arr = lik.getValue();
            lstImgbytes.add(arr);
        });

        return new ResponseEntity<List<byte[]>>(lstImgbytes, HttpStatus.OK);
    }


    @GetMapping(value = "/leerArchivo/{idArchivo}",consumes = {MediaType.ALL_VALUE}, produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public ResponseEntity<byte[]> leerArchivo(@PathVariable("idArchivo") Integer idArchivo) throws IOException {
        byte[] arr = picService.leerArchivo(idArchivo);
        return new ResponseEntity<byte[]>(arr, HttpStatus.OK);

    }

    @GetMapping(value = "/listarImagenesPorKrecordByte/{idArchivo}",consumes = {MediaType.ALL_VALUE}, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<byte[]>> listarImagenesPorKrecordByte(@PathVariable("idArchivo") Integer idArchivo) throws IOException {
        List<byte[]> arr = picService.listarImagenesPorKrecordByte(idArchivo);
        return new ResponseEntity<List<byte[]>>(arr, HttpStatus.OK);
    }

    //Krecord
    //Kpicture
    @GetMapping(value = "/listarImagenesPorKrecord/{idKnow}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Kpicture>> listarImagenesPorKrecord(@PathVariable("idKnow") Integer idKnow) throws IOException {
        List<Kpicture> lstImagenes = new ArrayList<>();
        lstImagenes = this.picService.listarImagenesPorKrecord(idKnow);
        return new ResponseEntity<List<Kpicture>>(lstImagenes, HttpStatus.OK);
    }

/*
    @GetMapping(value = "/listarKrecords", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Krecord>> listarKrecords() throws IOException {
        List<Krecord> lstTable =  this.service.listarKrecords();
        return new ResponseEntity<>(lstTable, HttpStatus.OK);
    }*/

    //***********************************************************************
    //LOGICA PARA CARGAR ARCHIVOS EN EL SERVIDOR LOCAL
    //***********************************************************************


    @PostMapping(value ="/upload")
    public Map<String,String> uploadFile(@RequestParam("file")MultipartFile multipartFile) {
        String path = storageService.store(multipartFile);
        String host = requestHttp.getRequestURL().toString().replace(requestHttp.getRequestURI(),"");
        String url = ServletUriComponentsBuilder
                .fromHttpUrl(host)
                .path("/knowledge/descargar/")
                .path(path)
                .toUriString();

        return Map.of("url",url);


    }

    @GetMapping(value="/descargar/{filename}")
    public ResponseEntity<Resource> getFile(@PathVariable String filename) throws IOException {
        Resource file = storageService.loadAsResource(filename);
        String contentType= Files.probeContentType(file.getFile().toPath());
        return ResponseEntity
                .ok()
                .header(HttpHeaders.CONTENT_TYPE,contentType)
                .header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=\""+ filename+"\"")
                .body(file);
    }

    //***********************************************************************
    //LOGICA MONITOREO DE INCIDENCIAS
    //***********************************************************************

    @GetMapping(value="/listadoTicketsMonitoreo")
    public ResponseEntity<List<Krecord>> listadoTicketsMonitoreo(){
        List<Krecord> lstTable =  this.service.listadoTicketsMonitoreo();
        return new ResponseEntity<>(lstTable, HttpStatus.OK);
    }



    @PutMapping("/actualizarEstadoKnowledge/{idKrecord}/{id_estado}/{id_responsable}")
    public ResponseEntity<Void> actualizarEstadoKnowledge(@PathVariable("idKrecord") Integer idKrecord,@PathVariable("id_estado") Integer id_estado,@PathVariable("id_responsable") Integer id_responsable ) throws Exception {
        this.service.actualizarEstadoKnowledge(idKrecord,id_estado,id_responsable);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping(value="/buscarPorSistema/{idSistema}")
    public ResponseEntity<List<Krecord>> buscarPorSistema(@PathVariable("idSistema") Integer idSistema){
        List<Krecord> lstTable =  this.service.buscarPorSistema(idSistema);
        return new ResponseEntity<>(lstTable, HttpStatus.OK);
    }

    @PutMapping("/deshabilitarKrecord/{idKrecord}")
    public ResponseEntity<Void> deshabilitarKrecord(@PathVariable("idKrecord") Integer idKrecord) throws Exception {
        this.service.deshabilitarKrecord(idKrecord);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping(value="/listadoTicketsActivos")
    public ResponseEntity<List<Krecord>> listadoTicketsActivos(){
        List<Krecord> lstTable =  this.service.listadoTicketsActivos();
        return new ResponseEntity<>(lstTable, HttpStatus.OK);
    }

    @PutMapping("/actualizarChekMonitoreoKrecord/{idKrecord}")
    public ResponseEntity<Void> actualizarChekMonitoreoKrecord(@PathVariable("idKrecord") Integer idKrecord) throws Exception {
        this.service.actualizarChekMonitoreoKrecord(idKrecord);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/actualizarChkSolucionMonitoreoKrecord/{idKrecord}")
    public ResponseEntity<Void> actualizarChkSolucionMonitoreoKrecord(@PathVariable("idKrecord") Integer idKrecord) throws Exception {
        this.service.actualizarChkSolucionMonitoreoKrecord(idKrecord);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping(value="/listadoTicketsLogros")
    public ResponseEntity<List<Krecord>> listadoTicketsLogros(){
        List<Krecord> lstTable =  this.service.listadoTicketsLogros();
        return new ResponseEntity<>(lstTable, HttpStatus.OK);
    }

    //OBTENER REGISTRO DE CONOCIMIENTO POR TITULO
    @GetMapping(value="/busquedadTicketTitulo/{titleError}")
    public ResponseEntity<List<Krecord>> busquedadTicketTitulo(@PathVariable("titleError") String titleError){
        List<Krecord> lstTable =  this.service.busquedadTicketTitulo(titleError);
        return new ResponseEntity<>(lstTable, HttpStatus.OK);
    }


}

