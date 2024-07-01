package com.livasof.appMdaWalivaBack.repository;

import com.livasof.appMdaWalivaBack.model.Categoria;
import com.livasof.appMdaWalivaBack.model.Sistema;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ICategoriaRepo extends IGenericRepo<Categoria,Integer>{

    @Query(value = "select * from categoria ca where ca.estadoreg = true order by ca.id_categoria asc",nativeQuery = true)
    List<Categoria> listarCategoriaActivas();
}
