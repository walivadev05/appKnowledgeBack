package com.livasof.appMdaWalivaBack.dto;


import com.livasof.appMdaWalivaBack.model.Parametro;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class RConsultaDTO {
    private Integer idConsulta;
    private String titulo;
    private String prevquery;
    private String primquery;
    private Boolean estadoreg;
    private Parametro parametro;
}
