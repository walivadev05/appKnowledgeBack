package com.livasof.appMdaWalivaBack.repository;

import com.livasof.appMdaWalivaBack.model.Krecord;
import com.livasof.appMdaWalivaBack.model.RConsulta;
import com.livasof.appMdaWalivaBack.model.Sistema;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ISistemaRepo extends IGenericRepo<Sistema,Integer>{

    @Query(value = "select * from Sistema si where si.estadoreg = true order by si.description asc",nativeQuery = true)
    List<Sistema> listarSistemaActivas();
}
