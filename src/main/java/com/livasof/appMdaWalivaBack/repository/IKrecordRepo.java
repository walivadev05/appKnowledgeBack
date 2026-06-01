package com.livasof.appMdaWalivaBack.repository;

import com.livasof.appMdaWalivaBack.model.Kpicture;
import com.livasof.appMdaWalivaBack.model.Krecord;
import com.livasof.appMdaWalivaBack.model.Nota;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IKrecordRepo extends IGenericRepo<Krecord,Integer> {
    /*
    @Query(value = "select kr.id_Krecord,kr.ticket,kr.title_Error,kr.description,kr.prevquery,kr.query,Ca.id_categoria,Ca.description cat,kr.id_sistema " +
            "FROM Krecord kr inner join Categoria Ca on kr.id_categoria = Ca.id_Categoria",nativeQuery = true)
    List<Krecord> listarKrecords();*/

    @Query(value = "select * from Krecord kr where kr.ticket=:ticket and kr.estadoreg = true",nativeQuery = true)
    Krecord obtenerPorTicket(@Param("ticket") String ticket);

    @Query(value = "SELECT kr.* FROM krecord kr where kr.check_seg = true and chk_solucionado = false and kr.estadoreg = true order by kr.issue desc",nativeQuery = true)
    List<Krecord> listadoTicketsMonitoreo();

    @Modifying
    @Transactional
    @Query(value = "update krecord set id_estado=:id_estado,id_responsable=:id_responsable where id_krecord=:idKrecord",nativeQuery = true)
    void actualizarEstadoKnowledge(@Param("idKrecord") Integer idKrecord,@Param("id_estado") Integer id_estado,@Param("id_responsable") Integer id_responsable);

    @Query(value = "SELECT kr.* FROM krecord kr where kr.id_sistema=:id_sistema and kr.estadoreg = true",nativeQuery = true)
    List<Krecord> buscarPorSistema(@Param("id_sistema") Integer id_sistema);

    @Modifying
    @Transactional
    @Query(value = "update krecord set estadoreg = false where id_krecord=:idKrecord",nativeQuery = true)
    void deshabilitarKrecord(@Param("idKrecord") Integer idKrecord);

    @Query(value = "SELECT kr.* FROM krecord kr where kr.estadoreg = true",nativeQuery = true)
    List<Krecord> listadoTicketsActivos();

    @Query(value = "select * from Krecord kr where kr.id_Krecord=:idKrecord and kr.estadoreg = true",nativeQuery = true)
    Krecord obtenerConocimientoPorIdKrecord(@Param("idKrecord") Integer idKrecord);

    @Modifying
    @Transactional
    @Query(value = "update krecord set check_seg = false where id_krecord=:idKrecord",nativeQuery = true)
    void actualizarChekMonitoreoKrecord(@Param("idKrecord") Integer idKrecord);

    @Modifying
    @Transactional
    @Query(value = "update krecord set chk_solucionado = true,check_seg = false where id_krecord=:idKrecord",nativeQuery = true)
    void actualizarChkSolucionMonitoreoKrecord(@Param("idKrecord") Integer idKrecord);

    @Query(value = "SELECT kr.* FROM krecord kr where chk_solucionado = true and kr.estadoreg = true order by kr.issue desc",nativeQuery = true)
    List<Krecord> listadoTicketsLogros();

    //buscar ticket por titulo de incidencia.
    @Query(value = "SELECT kr.* FROM krecord kr WHERE title_error LIKE %:titleError% and kr.estadoreg = true order by kr.issue desc",nativeQuery = true)
    List<Krecord> busquedadTicketTitulo(@Param("titleError") String titleError);

}
