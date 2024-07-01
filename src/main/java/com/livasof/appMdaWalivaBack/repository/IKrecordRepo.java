package com.livasof.appMdaWalivaBack.repository;

import com.livasof.appMdaWalivaBack.model.Kpicture;
import com.livasof.appMdaWalivaBack.model.Krecord;
import com.livasof.appMdaWalivaBack.model.Nota;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IKrecordRepo extends IGenericRepo<Krecord,Integer> {


    /*
    @Query(value = "select kr.id_Krecord,kr.ticket,kr.title_Error,kr.description,kr.prevquery,kr.query,Ca.id_categoria,Ca.description cat,kr.id_sistema " +
            "FROM Krecord kr inner join Categoria Ca on kr.id_categoria = Ca.id_Categoria",nativeQuery = true)
    List<Krecord> listarKrecords();*/

    @Query(value = "select * from Krecord kr where kr.ticket=:ticket ",nativeQuery = true)
    Krecord obtenerPorTicket(@Param("ticket") String ticket);

}
