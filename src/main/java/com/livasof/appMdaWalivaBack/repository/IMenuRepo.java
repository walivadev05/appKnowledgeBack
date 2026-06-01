package com.livasof.appMdaWalivaBack.repository;

import com.livasof.appMdaWalivaBack.model.Menu;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IMenuRepo extends IGenericRepo<Menu, Integer> {

    @Query(value = """
            select m.* from menu_role mr 
            inner join usuario_role ur on ur.id_role = mr.id_role 
            inner join menu m on m.id_menu = mr.id_menu 
            inner join usuario u on u.id_usuario = ur.id_usuario
            where u.username = :username
            order by id_menu
        """, nativeQuery = true)
    List<Menu> getMenusByUsername(@Param("username") String username);
}
