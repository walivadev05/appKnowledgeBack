package com.livasof.appMdaWalivaBack.repository;

import com.livasof.appMdaWalivaBack.model.Usuario;

public interface IUserRepo extends IGenericRepo<Usuario, Integer>  {

    //@Query("FROM User u WHERE u.username = ?")
    //Derived Query
    Usuario findOneByUsername(String username);
}
