package com.livasof.appMdaWalivaBack.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class NotaDTO {
    private Integer idNota;
    private String ticket;
    private String descripcion;
    private Boolean estadoreg ;
}
