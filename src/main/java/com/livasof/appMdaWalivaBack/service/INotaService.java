package com.livasof.appMdaWalivaBack.service;

import com.livasof.appMdaWalivaBack.model.Nota;
import java.util.List;

public interface INotaService extends ICRUD<Nota,Integer>{

    void deshabilitarNotaPorKrecord(Integer idNota,String ticket);
    List<Nota> listarNotasActivasPorKrecord (Integer idKrecord);
    List<Nota> obtenerNotasMonitoreo (Integer idKrecord);
}
