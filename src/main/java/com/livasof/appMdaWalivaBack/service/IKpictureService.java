package com.livasof.appMdaWalivaBack.service;

import com.livasof.appMdaWalivaBack.model.Kpicture;

import java.util.List;

public interface IKpictureService {

    int guardar(Kpicture kpicture);

    byte[] leerArchivo(Integer idKnow);
    List<Kpicture> listarImagenesPorKrecord(Integer idKnow);

    List<byte[]> listarImagenesPorKrecordByte(Integer idKnow);
}
