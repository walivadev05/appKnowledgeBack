package com.livasof.appMdaWalivaBack.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class NotaDTO {
    private Integer idNota;
    private String ticket;
    private String descripcion;
    private Boolean estadoreg ;
    private Integer idKrecord;
    private Integer tipo ;
    private LocalDateTime fechaReg;
}
