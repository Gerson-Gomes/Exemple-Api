package com.example.exempleinc.Repositories;

import com.example.exempleinc.Model.Setor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface SetorRepository extends JpaRepository<Setor, Long> {

    Optional<Setor> findByNome(String nome);

    Setor findBySectorId(Long sectorId);


    @Transactional
    void deleteByNome(String nome);
}
