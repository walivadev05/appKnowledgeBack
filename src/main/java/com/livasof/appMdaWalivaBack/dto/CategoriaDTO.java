package com.livasof.appMdaWalivaBack.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class CategoriaDTO {
    private Integer idCategoria;
    private String description;
    private Boolean estadoreg = true;
}
