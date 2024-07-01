package com.livasof.appMdaWalivaBack.repository;


import com.livasof.appMdaWalivaBack.model.ArchivoKrecord;
import com.livasof.appMdaWalivaBack.model.Nota;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IArchivoKrecordRepo extends IGenericRepo<ArchivoKrecord,Integer>{

   @Query(value = "select * from archivo_krecord ak where ak.id_Krecord=:idKrecord and ak.estadoreg = true order by ak.id_archivo_krec asc",nativeQuery = true)
    List<ArchivoKrecord> listarArchivosActivosPorKrecord(@Param("idKrecord") Integer idKrecord);

    @Modifying
    @Transactional
    @Query(value = "update archivo_krecord set estadoreg = false where id_archivo_krec=:idArchivo",nativeQuery = true)
    void deshabilitarArchivo(@Param("idArchivo") Integer idArchivo);

}
