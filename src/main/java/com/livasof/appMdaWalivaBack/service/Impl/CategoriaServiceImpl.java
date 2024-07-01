package com.livasof.appMdaWalivaBack.service.Impl;

import com.livasof.appMdaWalivaBack.model.Categoria;
import com.livasof.appMdaWalivaBack.model.RConsulta;
import com.livasof.appMdaWalivaBack.model.Sistema;
import com.livasof.appMdaWalivaBack.repository.ICategoriaRepo;
import com.livasof.appMdaWalivaBack.repository.IGenericRepo;
import com.livasof.appMdaWalivaBack.service.ICategoriaService;
import com.livasof.appMdaWalivaBack.service.ISistemaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaServiceImpl extends CRUDImpl<Categoria,Integer> implements ICategoriaService {

    private final ICategoriaRepo repo;

    @Override
    protected IGenericRepo<Categoria, Integer> getRepo() {
        return repo;
    }

    @Override
    public void deshabilitarCategoria(Integer id, Integer opcion) {

    }

    @Override
    public List<Categoria> listarCategoriaActivas() {
        return repo.listarCategoriaActivas();
    }
}
