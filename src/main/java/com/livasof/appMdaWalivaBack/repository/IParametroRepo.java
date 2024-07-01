package com.livasof.appMdaWalivaBack.repository;

import com.livasof.appMdaWalivaBack.model.Categoria;
import com.livasof.appMdaWalivaBack.model.Parametro;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IParametroRepo extends IGenericRepo<Parametro,Integer>{

   @Query(value = "select * from parametro p where p.correlativo<>0 and p.prefijo =:idPrefijo",nativeQuery = true)
    public List<Parametro> lstParametroPorPrefijo(@Param("idPrefijo") Integer idPrefijo);

    @Query(value = "select * from parametro pa where pa.estadoreg = true order by pa.id_parametro asc",nativeQuery = true)
    List<Parametro> listarParametroActivas();


}
