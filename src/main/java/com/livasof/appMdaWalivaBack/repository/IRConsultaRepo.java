package com.livasof.appMdaWalivaBack.repository;

import com.livasof.appMdaWalivaBack.model.Krecord;
import com.livasof.appMdaWalivaBack.model.RConsulta;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IRConsultaRepo extends IGenericRepo<RConsulta,Integer> {
    @Query(value = "select * from RConsulta rc where rc.estadoreg = true  and rc.id_parametro not in (select p.id_parametro from parametro p where p.prefijo = 1 and  p.correlativo in (0,1)) order by rc.id_consulta asc",nativeQuery = true)
    List<RConsulta> listaRConsultaActivas();

    //buscar ticket por titulo de incidencia.
    @Query(value = "select * from RConsulta rc WHERE rc.titulo LIKE %:filtro% and rc.estadoreg = true order by rc.id_consulta asc",nativeQuery = true)
    List<RConsulta> busquedadQueryTitulo(@Param("filtro") String titulo);

    @Query(value = "select * from RConsulta rc WHERE rc.prevquery LIKE %:filtro% and rc.estadoreg = true order by rc.id_consulta asc",nativeQuery = true)
    List<RConsulta> busquedadQueryPorPrevQuery(@Param("filtro") String filtro);

    @Query(value = "select * from RConsulta rc WHERE rc.primquery LIKE %:filtro% and rc.estadoreg = true order by rc.id_consulta asc",nativeQuery = true)
    List<RConsulta> busquedadQueryPrimQuery(@Param("filtro") String filtro);

    @Query(value = "select * from RConsulta rc \n" +
            "WHERE rc.estadoreg = true \n" +
            "and rc.id_parametro in (select p.id_parametro from parametro p where p.prefijo = 1 \n" +
            "and  p.correlativo not in (0,1)\n" +
            "and p.titulo LIKE %:filtro%)",nativeQuery = true)
    List<RConsulta> busquedadQueryBaseDatos(@Param("filtro") String filtro);

}
