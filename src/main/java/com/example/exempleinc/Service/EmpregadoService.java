package com.example.exempleinc.Service;

import com.example.exempleinc.Model.Empregado;
import com.example.exempleinc.Repositories.EmpregadoRepository;
import org.springframework.stereotype.Service;

@Service
public class EmpregadoService {

    private final EmpregadoRepository empregadoRepository;

    public EmpregadoService(EmpregadoRepository empregadoRepository) {
        this.empregadoRepository = empregadoRepository;
    }

    //Metodos de Criação de usuario
    public void createEmpregado(Empregado e) {
        empregadoRepository.saveAndFlush(e);

    }

    //Metodos de localizar usuario
    public Empregado findById(Long id) {
        return empregadoRepository.findById(id).get();
    }

    public Empregado findByCpf(String cpf) {
        return empregadoRepository.findByCpf(cpf).orElseThrow(
                () -> new RuntimeException("Deu erro ao buscar Empregado")
        );
    }

    //Metodos de atualizar usuario
    public void updateEmpregado(Empregado e) {
        if (e.getId() != null && e.getCpf() != null && e.getNome() != null && e.getSetor() != null && e.getSalario() != null) {
            empregadoRepository.saveAndFlush(e);
        }
    }

    public void updateById(Empregado e) {
        empregadoRepository.saveAndFlush(findById(e.getId()));
    }


    //Metodos de deletar usuario

    public void deleteById(Long id) {
        empregadoRepository.deleteById(id);
    }

    public void deleteByCpf(String cpf) {
        empregadoRepository.deleteByCpf(cpf);
    }

}
