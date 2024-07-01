package com.livasof.appMdaWalivaBack.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="Kpicture")
public class Kpicture {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idKpicture;

//    @JsonIgnore
//    @ManyToOne
//    @JoinColumn(name = "id_Krecord", nullable = false)
//    private Krecord Krecord;

    private String filename;

    private String filetype;

    private byte[] value;

}
