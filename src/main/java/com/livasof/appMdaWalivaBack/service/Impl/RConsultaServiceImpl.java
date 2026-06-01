package com.livasof.appMdaWalivaBack.service.Impl;

import com.livasof.appMdaWalivaBack.model.RConsulta;
import com.livasof.appMdaWalivaBack.repository.IGenericRepo;
import com.livasof.appMdaWalivaBack.repository.IRConsultaRepo;
import com.livasof.appMdaWalivaBack.service.IRConsultaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RConsultaServiceImpl extends CRUDImpl<RConsulta, Integer> implements IRConsultaService {
    private final IRConsultaRepo repo;

    @Override
    protected IGenericRepo<RConsulta, Integer> getRepo() {
        return repo;
    }

    @Override
    public void deshabilitarRConsulta(Integer id, Integer opcion) {

    }

    @Override
    public List<RConsulta> listaRConsultaActivas() {

        return repo.listaRConsultaActivas();
    }

    @Override
    public List<RConsulta> busquedadQueryTitulo(String titulo) {
        return repo.busquedadQueryTitulo(titulo);
    }

    @Override
    public List<RConsulta> busquedadQueryPorCampo(String campo, String filtro) {

        switch (campo) {
            case "titulo":
                return repo.busquedadQueryTitulo(filtro);
            case "prevquery":
                return repo.busquedadQueryPorPrevQuery(filtro);
            case "primquery":
                return repo.busquedadQueryPrimQuery(filtro);
            case "Base":
                return repo.busquedadQueryBaseDatos(filtro);
            default:
                throw new RuntimeException(
                        "Campo inválido"
                );
        }
    }
}
