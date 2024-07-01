package com.livasof.appMdaWalivaBack.repository;

import com.livasof.appMdaWalivaBack.model.RConsulta;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface IRConsultaRepo extends IGenericRepo<RConsulta,Integer> {

    @Query(value = "select * from RConsulta rc where rc.estadoreg = true order by rc.id_consulta asc",nativeQuery = true)
    List<RConsulta> listaRConsultaActivas();
}
