package com.livasof.appMdaWalivaBack.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)

public class ParametroDTO {

    private Integer idParametro;
    private Integer prefijo;
    private Integer correlativo;
    private String titulo;
    private String descripcion;
    private LocalDate fechareg;
    private LocalDate fechamod;
    private Boolean estadoreg =true;


}
