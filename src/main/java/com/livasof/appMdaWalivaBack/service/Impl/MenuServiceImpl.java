package com.livasof.appMdaWalivaBack.service.Impl;

import com.livasof.appMdaWalivaBack.model.Menu;
import com.livasof.appMdaWalivaBack.repository.IGenericRepo;
import com.livasof.appMdaWalivaBack.repository.IMenuRepo;
import com.livasof.appMdaWalivaBack.service.IMenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuServiceImpl extends CRUDImpl<Menu, Integer> implements IMenuService {

    private final IMenuRepo repo;

    @Override
    protected IGenericRepo<Menu, Integer> getRepo() {
        return repo;
    }

    @Override
    public List<Menu> getMenusByUsername(String username) {
        //String contextSessionUser = SecurityContextHolder.getContext().getAuthentication().getName();
        return repo.getMenusByUsername(username);
    }
}
