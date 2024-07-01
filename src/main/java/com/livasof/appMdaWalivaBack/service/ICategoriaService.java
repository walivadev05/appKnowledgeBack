package com.livasof.appMdaWalivaBack.service;

import com.livasof.appMdaWalivaBack.model.Categoria;
import com.livasof.appMdaWalivaBack.model.RConsulta;
import com.livasof.appMdaWalivaBack.model.Sistema;

import java.util.List;

public interface ICategoriaService extends ICRUD<Categoria,Integer>{

    void deshabilitarCategoria(Integer id,Integer opcion);
    List<Categoria> listarCategoriaActivas ();
}
