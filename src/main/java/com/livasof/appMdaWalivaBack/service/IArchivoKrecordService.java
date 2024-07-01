package com.livasof.appMdaWalivaBack.service;

import com.livasof.appMdaWalivaBack.model.ArchivoKrecord;


import java.util.List;

public interface IArchivoKrecordService extends ICRUD<ArchivoKrecord,Integer>{
    void deshabilitarArchivo(Integer idArchivo);
    List<ArchivoKrecord> listarArchivosActivosPorKrecord (Integer idArchivo);
}
