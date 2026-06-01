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
    public List<Krecord> listadoTicketsMonitoreo() {
        return repo.listadoTicketsMonitoreo();
    }

    @Override
    public Krecord obtenerPorTicket(String ticket) {
        return repo.obtenerPorTicket(ticket);
    }

    @Override
    public void actualizarEstadoKnowledge(Integer idKrecord,Integer id_estado,Integer id_responsable) {
        repo.actualizarEstadoKnowledge(idKrecord,id_estado,id_responsable);

    }

    @Override
    public List<Krecord> buscarPorSistema(Integer id_sistema) {

        return repo.buscarPorSistema(id_sistema);
    }

    @Override
    public void deshabilitarKrecord(Integer idKrecord) {
        repo.deshabilitarKrecord(idKrecord);
    }

    @Override
    public List<Krecord> listadoTicketsActivos() {
        return repo.listadoTicketsActivos();
    }

    @Override
    public Krecord obtenerConocimientoPorIdKrecord(Integer idKrecord) {
        return repo.obtenerConocimientoPorIdKrecord(idKrecord);
    }

    @Override
    public void actualizarChekMonitoreoKrecord(Integer idKrecord) {
        repo.actualizarChekMonitoreoKrecord(idKrecord);
    }

    @Override
    public void actualizarChkSolucionMonitoreoKrecord(Integer idKrecord) {
        repo.actualizarChkSolucionMonitoreoKrecord(idKrecord);
    }
    @Override
    public List<Krecord> listadoTicketsLogros() {
        return repo.listadoTicketsLogros();
    }

    @Override
    public List<Krecord> busquedadTicketTitulo(String titleError) {
        return repo.busquedadTicketTitulo(titleError);
    }


    /*
    @Override
    public List<Krecord> listarKrecords() {
        return repo.listarKrecords();
    }*/
}
