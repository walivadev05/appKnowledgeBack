package com.livasof.appMdaWalivaBack.repository;

import com.livasof.appMdaWalivaBack.model.RConsulta;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface IRConsultaRepo extends IGenericRepo<RConsulta,Integer> {

    @Query(value = "select * from RConsulta rc where rc.estadoreg = true  and rc.id_parametro not in (select p.id_parametro from parametro p where p.prefijo = 1 and  p.correlativo in (0,1)) order by rc.id_consulta asc",nativeQuery = true)
    List<RConsulta> listaRConsultaActivas();
}
