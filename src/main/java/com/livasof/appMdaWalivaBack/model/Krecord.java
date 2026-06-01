package com.livasof.appMdaWalivaBack.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "Krecord")
public class Krecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idKrecord;

    @Column(name = "ticket", nullable = true, length = 7)
    private String ticket;

    @Column(name = "titleError", nullable = false, length = 200)
    private String titleError;

    @Column(name = "description", nullable = false, length = 2000)
    private String description;

    @Column(name = "des_solucion", nullable = false, length = 2000)
    private String des_solucion;

    @Column(name = "nombreArchivo", nullable = true, length = 200)
    private String nombreArchivo;

    @Column(name = "issue", nullable = false, length = 7)
    private String issue;

    @Column(name = "fechaReg",nullable = false)
    private LocalDateTime fechaReg;

    @Column(name = "check_seg",nullable = false)
    private Boolean check_seg = false;

    @Column(name = "chk_solucionado",nullable = false)
    private Boolean chk_solucionado = false;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_consulta", nullable = false, foreignKey = @ForeignKey(name = "FK_CONSULT_RCONSULTA"))
    private RConsulta rConsulta;

    @ManyToOne
    @JoinColumn(name = "id_sistema", nullable = false, foreignKey = @ForeignKey(name = "FK_CONSULT_SISTEMA"))
    private Sistema sistem;

    @ManyToOne
    @JoinColumn(name = "id_categoria", nullable = false, foreignKey = @ForeignKey(name = "FK_CONSULT_CATEGORIA"))
    private Categoria categoria;

    @ManyToOne
    @JoinColumn(name = "id_parametro", nullable = false, foreignKey = @ForeignKey(name = "FK_CONSULT_PARAMETRO"))
    private Parametro parametro;

    @ManyToOne
    @JoinColumn(name = "id_estado", nullable = false, foreignKey = @ForeignKey(name = "FK_ESTADO_PARAMETRO"))
    private Parametro estado;

    @ManyToOne
    @JoinColumn(name = "id_responsable", nullable = false, foreignKey = @ForeignKey(name = "FK_RESPONSABLE_PARAMETRO"))
    private Parametro responsable;

    @Column(name = "estadoreg",nullable = false)
    private Boolean estadoreg ;


    //@OneToMany(mappedBy = "Krecord", cascade = CascadeType.ALL,orphanRemoval = true,
    //CascadeType.ALL: cuando esta habilitado registra en esta tabla, sino lo consideramos esta propiedad
    //  no registraria tabla ArchivoKrecord
    //orphanRemoval:
    //en false: Al actualizar no elimina registros asignados para esta relacion tabla ArchivoKrecord
    //en true: Al actualizar  elimina registros asignados para esta relacion tabla ArchivoKrecord
    @OneToMany(mappedBy = "Krecord",cascade = CascadeType.ALL,orphanRemoval = false, fetch = FetchType.LAZY)
    private List<ArchivoKrecord> listArchivoKrecord;

}

 /*@Column(name = "prevquery", nullable = true, length = 2000)
    private String prevquery;

    @Column(name = "query", nullable = true, length = 2000)
    private String query;


    @Column(name = "url", nullable = true, length = 200)
    private String url;*/

/*@OneToMany(mappedBy = "Krecord", cascade = { CascadeType.PERSIST, CascadeType.MERGE,
            CascadeType.REMOVE }, fetch = FetchType.LAZY, orphanRemoval = true)*/
//Codigo para relacionar imagenes
    /*@OneToMany(mappedBy = "Krecord", cascade = CascadeType.ALL,orphanRemoval = true,
            fetch = FetchType.LAZY)
    private List<Kpicture> listKpicture;*/
