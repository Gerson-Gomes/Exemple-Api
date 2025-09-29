package com.example.exempleinc.Service;

import com.example.exempleinc.Model.Setor;
import com.example.exempleinc.Repositories.SetorRepository;
import org.springframework.stereotype.Service;

@Service
public class SetorService {

    private final SetorRepository setorRepository;

    public SetorService(SetorRepository setorRepository) {
        this.setorRepository = setorRepository;
    }

    //Create
    public void createSetor(Setor setor) {
        setorRepository.saveAndFlush(setor);
    }


    //Read
    public Setor findBySectorId(Long sectorId) {
        return setorRepository.findBySectorId(sectorId);
    }

    public Setor findByNome(String nome) {
        return setorRepository.findByNome(nome).orElseThrow(() -> new RuntimeException("Deu erro ao buscar Setor"));
    }


    //Update
    public void saveSetor(Setor setor) {
        if (setor.getNome() != null && setor.getNumeroDeMembros() != null) {
            setorRepository.saveAndFlush(setor);
        }

    }

    public void saveSetorById(Long id, Setor setor) {
        Setor setorEntity = findBySectorId(id);
        Setor newSetor = Setor.builder()
                .sectorId(setor.getSectorId() != null ? setor.getSectorId() : setorEntity.getSectorId())
                .nome(setor.getNome() != null ? setor.getNome() : setorEntity.getNome())
                .numeroDeMembros(setor.getNumeroDeMembros() != null ? setor.getNumeroDeMembros() : setorEntity.getNumeroDeMembros()).build();
        setorRepository.saveAndFlush(newSetor);

    }

    //Delete
    public void deleteSetorById(Long id) {
        setorRepository.deleteById(id);
    }

    public void deleteSetorByNome(String nome) {
        setorRepository.deleteByNome(nome);
    }

}
