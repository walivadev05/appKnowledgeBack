package com.livasof.appMdaWalivaBack.service.Impl;

import com.livasof.appMdaWalivaBack.model.Parametro;
import com.livasof.appMdaWalivaBack.model.RConsulta;
import com.livasof.appMdaWalivaBack.repository.IGenericRepo;
import com.livasof.appMdaWalivaBack.repository.IParametroRepo;
import com.livasof.appMdaWalivaBack.service.ICRUD;
import com.livasof.appMdaWalivaBack.service.IParametroService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ParametroServiceImp extends CRUDImpl<Parametro,Integer> implements IParametroService {

    private  final IParametroRepo repo;

    @Override
    protected IGenericRepo<Parametro, Integer> getRepo() {
        return repo;
    }

    @Override
    public List<Parametro> lstParametroPorPrefijo(Integer idPrefijo) {
        return repo.lstParametroPorPrefijo(idPrefijo);
    }

    @Override
    public void deshabilitarParametro(Integer id, Integer opcion) {

    }

    @Override
    public List<Parametro> listarParametroActivas() {
        return repo.listarParametroActivas();
    }


}
