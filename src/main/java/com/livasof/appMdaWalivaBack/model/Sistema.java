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
@Table(name = "Sistema")
public class Sistema {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idSistema;

    @Column(name = "description", nullable = false, length = 100)
    private String description;

    @Column(name = "estadoreg",nullable = false)
    private Boolean estadoreg = true;

}



