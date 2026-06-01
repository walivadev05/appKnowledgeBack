package com.livasof.appMdaWalivaBack.repository;

import com.livasof.appMdaWalivaBack.model.Kpicture;
import com.livasof.appMdaWalivaBack.model.Nota;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface INotaRepo extends IGenericRepo<Nota,Integer>{
    //NO OLVIDAR LOS DOS PUNTOS EN EL PARAMETRO. no.ticket=:ticket
    @Query(value = "select * from nota no where no.id_krecord=:idKrecord and no.tipo = 1 and no.estadoreg = true order by no.id_nota asc",nativeQuery = true)
    List<Nota> listarNotasActivasPorKrecord(@Param("idKrecord") Integer idKrecord);


    @Query(value = "select * from nota no where no.id_krecord=:idKrecord and no.tipo = 2 order by no.id_nota asc",nativeQuery = true)
    List<Nota> obtenerNotasMonitoreo(@Param("idKrecord") Integer idKrecord);

    @Modifying
    @Transactional
    @Query(value = "update nota set estadoreg = false where id_nota=:idNota and ticket=:ticket",nativeQuery = true)
            void deshabilitarNotaPorKrecord(@Param("idNota") Integer idNota,@Param("ticket") String ticket);




}
