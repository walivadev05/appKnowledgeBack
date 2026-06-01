package com.livasof.appMdaWalivaBack.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "Nota")
public class Nota {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idNota;

    @Column(name = "ticket", nullable = false, length = 100)
    private String ticket;

    @Column(name = "descripcion", nullable = false, length = 2000)
    private String descripcion;

    @Column(name = "estadoreg",nullable = false)
    private Boolean estadoreg ;

    @Column(name = "idKrecord",nullable = false)
    private Integer idKrecord ;

    @Column(name = "tipo",nullable = false)
    private Integer tipo ;

    @Column(name = "fechaReg",nullable = false)
    private LocalDateTime fechaReg;

}
