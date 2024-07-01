package com.livasof.appMdaWalivaBack.service;

import com.livasof.appMdaWalivaBack.model.RConsulta;

import java.util.List;

public interface IRConsultaService extends ICRUD<RConsulta,Integer>{

    void deshabilitarRConsulta(Integer id,Integer opcion);
    List<RConsulta> listaRConsultaActivas ();

}
