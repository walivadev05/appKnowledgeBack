package com.livasof.appMdaWalivaBack.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "RConsulta")
public class RConsulta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idConsulta;

    @Column(name = "titulo", nullable = false, length = 400)
    private String titulo;

    @Column(name = "prevquery", nullable = false, length = 2000)
    private String prevquery;

    @Column(name = "primquery", nullable = false, length = 2000)
    private String primquery;

    @Column(name = "estadoreg")
    private Boolean estadoreg;

    @ManyToOne
    @JoinColumn(name = "id_parametro", nullable = false, foreignKey = @ForeignKey(name = "FK_RCONSULTA_PARAMETRO"))
    private Parametro parametro;
}
