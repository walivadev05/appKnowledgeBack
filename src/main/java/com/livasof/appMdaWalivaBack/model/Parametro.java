package com.livasof.appMdaWalivaBack.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "parametro")
public class Parametro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idParametro;

    @Column(name = "prefijo",nullable=false)
    private Integer prefijo;

    @Column(name = "correlativo",nullable=false)
    private Integer correlativo;

    @Column(name = "titulo",nullable=false)
    private String titulo;

    @Column(name = "descripcion", nullable = false, length = 100)
    private String descripcion;

    @Column(name = "fechareg")
    private LocalDate fechareg;

    @Column(name = "fechamod")
    private LocalDate fechamod;

    @Column(name = "estadoreg")
    private Boolean estadoreg = true;

}
