package com.livasof.appMdaWalivaBack.service;

import com.livasof.appMdaWalivaBack.model.Krecord;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IKrecordService extends ICRUD<Krecord,Integer> {

   List<Krecord> listadoTicketsMonitoreo();

    Krecord obtenerPorTicket (String ticket);

    void actualizarEstadoKnowledge(Integer idKrecord,Integer id_estado,Integer id_responsable);
    //Krecord actualizarTicketKnowledge( Krecord krecord, Integer id);

    List<Krecord> buscarPorSistema(Integer id_sistema);

    void deshabilitarKrecord(Integer idKrecord);

    List<Krecord> listadoTicketsActivos();

    Krecord obtenerConocimientoPorIdKrecord(Integer idKrecord);

    void actualizarChekMonitoreoKrecord(Integer idKrecord);

    void actualizarChkSolucionMonitoreoKrecord(Integer idKrecord);

    List<Krecord> listadoTicketsLogros();

    List<Krecord> busquedadTicketTitulo(String titleError);
}
