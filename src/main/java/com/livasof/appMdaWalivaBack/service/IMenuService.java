package com.livasof.appMdaWalivaBack.service;

import com.livasof.appMdaWalivaBack.model.Menu;

import java.util.List;

public interface IMenuService extends ICRUD<Menu, Integer> {

    List<Menu> getMenusByUsername(String username);

}
