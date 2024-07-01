package com.livasof.appMdaWalivaBack.service.Impl;

import com.livasof.appMdaWalivaBack.model.Kpicture;
import com.livasof.appMdaWalivaBack.repository.IKpictureRepo;
import com.livasof.appMdaWalivaBack.repository.IKrecordRepo;
import com.livasof.appMdaWalivaBack.service.IKpictureService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class KpictureServiceImpl implements IKpictureService {

    private final IKpictureRepo repo;


    @Override
    public int guardar(Kpicture kpicture) {
        Kpicture ar = repo.save(kpicture);
        return ar.getIdKpicture() ;
    }

    @Override
    public byte[] leerArchivo(Integer idKnow) {
        Optional<Kpicture> op = repo.findById(idKnow);
        return op.get().getValue();
    }

    @Override
    public List<Kpicture> listarImagenesPorKrecord(Integer idKnow) {
        //List<K_imagen> listKImagen = dao.listarImagenesPorKnowledge(idKnow);
        return repo.listarImagenesPorKrecord(idKnow);
    }

    @Override
    public List<byte[]> listarImagenesPorKrecordByte(Integer idKnow) {
        List<byte[]> listImagenes = new ArrayList<byte[]>();
        List<Kpicture> listKImagen = repo.listarImagenesPorKrecord(idKnow);

        listKImagen.forEach( lik ->{
            listImagenes.add(lik.getValue());
        });
        return listImagenes;
    }
}
