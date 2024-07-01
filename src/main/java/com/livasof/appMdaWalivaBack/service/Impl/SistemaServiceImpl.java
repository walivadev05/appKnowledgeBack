package com.livasof.appMdaWalivaBack.service.Impl;


import com.livasof.appMdaWalivaBack.model.RConsulta;
import com.livasof.appMdaWalivaBack.model.Sistema;
import com.livasof.appMdaWalivaBack.repository.IGenericRepo;
import com.livasof.appMdaWalivaBack.repository.ISistemaRepo;
import com.livasof.appMdaWalivaBack.service.ISistemaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SistemaServiceImpl extends CRUDImpl<Sistema,Integer> implements ISistemaService {

    private final ISistemaRepo repo;
    @Override
    protected IGenericRepo<Sistema, Integer> getRepo() {
        return repo;
    }


    @Override
    public void deshabilitarSistema(Integer id, Integer opcion) {

    }

    @Override
    public List<Sistema> listarSistemaActivas() {
        return repo.listarSistemaActivas();
    }
}
