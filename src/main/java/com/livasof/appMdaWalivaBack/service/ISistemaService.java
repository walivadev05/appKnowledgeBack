package com.livasof.appMdaWalivaBack.service;

import com.livasof.appMdaWalivaBack.model.RConsulta;
import com.livasof.appMdaWalivaBack.model.Sistema;

import java.util.List;

public interface ISistemaService extends ICRUD<Sistema,Integer>{
    void deshabilitarSistema(Integer id,Integer opcion);
    List<Sistema> listarSistemaActivas ();
}
