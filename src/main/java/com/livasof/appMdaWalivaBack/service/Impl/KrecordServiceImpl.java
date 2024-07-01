package com.livasof.appMdaWalivaBack.service.Impl;

import com.livasof.appMdaWalivaBack.model.Krecord;
import com.livasof.appMdaWalivaBack.repository.IGenericRepo;
import com.livasof.appMdaWalivaBack.repository.IKrecordRepo;
import com.livasof.appMdaWalivaBack.service.IKrecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KrecordServiceImpl extends CRUDImpl<Krecord,Integer> implements IKrecordService {

    private final IKrecordRepo repo;
    @Override
    protected IGenericRepo<Krecord, Integer> getRepo() {
        return repo;
    }

    @Override
    public Krecord save(Krecord krecord) {
        krecord.getListArchivoKrecord().forEach(d ->{
            d.setKrecord(krecord);
        });
        return repo.save(krecord);
    }

    @Override
    public Krecord obtenerPorTicket(String ticket) {
        return repo.obtenerPorTicket(ticket);
    }


    /*
    @Override
    public List<Krecord> listarKrecords() {
        return repo.listarKrecords();
    }*/
}
