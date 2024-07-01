package com.livasof.appMdaWalivaBack.service.Impl;

import com.livasof.appMdaWalivaBack.model.ArchivoKrecord;
import com.livasof.appMdaWalivaBack.repository.IArchivoKrecordRepo;
import com.livasof.appMdaWalivaBack.repository.IGenericRepo;
import com.livasof.appMdaWalivaBack.service.IArchivoKrecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArchivoKrecordServiceImpl extends CRUDImpl<ArchivoKrecord,Integer> implements IArchivoKrecordService {

    private final IArchivoKrecordRepo repo;
    @Override
    protected IGenericRepo<ArchivoKrecord, Integer> getRepo() {
        return repo;
    }

    @Override
    public void deshabilitarArchivo(Integer idArchivo) {
        repo.deshabilitarArchivo(idArchivo);
    }

    @Override
    public List<ArchivoKrecord> listarArchivosActivosPorKrecord(Integer idArchivo) {
        return repo.listarArchivosActivosPorKrecord(idArchivo);
    }


}
