package com.livasof.appMdaWalivaBack.dto;

import com.livasof.appMdaWalivaBack.model.Krecord;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class ArchivoKrecordDTO {

    private Integer idArchivoKrec;
    private Krecord Krecord;
    private Integer IndiceArchivo;
    private Integer tipoArchivo;
    private String nombreArchivo;
    private String url;
    private Boolean estadoreg;
}
