package com.livasof.appMdaWalivaBack.repository;

import com.livasof.appMdaWalivaBack.model.Kpicture;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IKpictureRepo extends IGenericRepo<Kpicture,Integer> {

    @Query(value = "select * from Kpicture ki where ki.id_krecord = :idKrecord",nativeQuery = true)
    List<Kpicture> listarImagenesPorKrecord(@Param("idKrecord") Integer idKrecord);
}
