package com.livasof.appMdaWalivaBack.service;

import com.livasof.appMdaWalivaBack.model.Parametro;
import com.livasof.appMdaWalivaBack.model.RConsulta;

import java.util.List;

public interface IParametroService extends ICRUD <Parametro,Integer>{

   List<Parametro> lstParametroPorPrefijo (Integer idPrefijo);

   void deshabilitarParametro(Integer id,Integer opcion);
   List<Parametro> listarParametroActivas ();

}
