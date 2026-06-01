package com.livasof.appMdaWalivaBack.service.Impl;

import com.livasof.appMdaWalivaBack.model.Kpicture;
import com.livasof.appMdaWalivaBack.model.Nota;
import com.livasof.appMdaWalivaBack.model.Sistema;
import com.livasof.appMdaWalivaBack.repository.IGenericRepo;
import com.livasof.appMdaWalivaBack.repository.INotaRepo;
import com.livasof.appMdaWalivaBack.repository.ISistemaRepo;
import com.livasof.appMdaWalivaBack.service.INotaService;
import com.livasof.appMdaWalivaBack.service.ISistemaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotaServiceImpl extends CRUDImpl<Nota,Integer> implements INotaService {

    private final INotaRepo repo;
    @Override
    protected IGenericRepo<Nota, Integer> getRepo() {
        return repo;
    }


    @Override
    public void deshabilitarNotaPorKrecord(Integer idNota,String ticket) {
        repo.deshabilitarNotaPorKrecord(idNota,ticket);
    }

    @Override
    public List<Nota> listarNotasActivasPorKrecord(Integer idKrecord) {

        return repo.listarNotasActivasPorKrecord(idKrecord);
    }

    @Override
    public List<Nota> obtenerNotasMonitoreo(Integer idKrecord) {

        return repo.obtenerNotasMonitoreo(idKrecord);
    }

}
