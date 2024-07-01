package com.livasof.appMdaWalivaBack.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="ArchivoKrecord")
public class ArchivoKrecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idArchivoKrec;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "id_Krecord", nullable = false)
    private Krecord Krecord;

    @Column(name = "indiceArchivo", nullable = true, length = 200)
    private Integer indiceArchivo;

    @Column(name = "tipoArchivo", nullable = true, length = 200)
    private Integer tipoArchivo;

    @Column(name = "nombreArchivo", nullable = true, length = 200)
    private String nombreArchivo;

    @Column(name = "url", nullable = true, length = 200)
    private String url;

    @Column(name = "estadoreg")
    private Boolean estadoreg;

}

//
//    @PostMapping(value = "/guardarkrecord", consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
//    public Krecord guardarkrecord(@RequestPart("krecord") Krecord ObjKnow, @RequestPart("files") List<MultipartFile> files ) throws IOException {
//
//        //Inicializamos la tabla principal krecord a insertar
//        Krecord know = ObjKnow;
//
////        Registramos listado de archivo enviado del front en una ubicacion especifica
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
//            if(Objects.equals(know.getNombreArchivo(), path)){
//                arch.setIndiceArchivo(1);
//                arch.setTipoArchivo(1);
//            }else {
//                arch.setIndiceArchivo(1);
//                arch.setTipoArchivo(2);
//            }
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