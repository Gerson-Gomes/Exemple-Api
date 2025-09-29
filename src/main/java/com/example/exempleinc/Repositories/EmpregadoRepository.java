package com.example.exempleinc.Repositories;

import com.example.exempleinc.Model.Empregado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface EmpregadoRepository extends JpaRepository<Empregado, Long> {

    Optional<Empregado> findByCpf(String cpf);


    @Transactional
    void deleteByCpf(String cpf);

}
