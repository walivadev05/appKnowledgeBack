package com.livasof.appMdaWalivaBack.service;

import com.livasof.appMdaWalivaBack.model.Krecord;
import com.livasof.appMdaWalivaBack.model.Nota;

import java.util.List;

public interface IKrecordService extends ICRUD<Krecord,Integer> {

   // List<Krecord> listarKrecords();


    Krecord obtenerPorTicket (String ticket);
}
