package com.example.exempleinc.Controller;


import com.example.exempleinc.Model.Empregado;
import com.example.exempleinc.Service.EmpregadoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/empregado")
@RequiredArgsConstructor
public class EmpregadoController {

    private final EmpregadoService empregadoService;


    @PostMapping
    public ResponseEntity<Void> save(@RequestBody Empregado empregado) {

        empregadoService.createEmpregado(empregado);
        return ResponseEntity.ok().build();
    }


    @GetMapping("/cpf")
    public ResponseEntity<Empregado> findByCpf(@RequestParam String cpf) {
        return ResponseEntity.ok(empregadoService.findByCpf(cpf));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Empregado> findById(@PathVariable Long id) {
        return ResponseEntity.ok(empregadoService.findById(id));
    }


    @PutMapping
    public ResponseEntity<Empregado> update(@RequestBody Empregado empregado) {
        empregadoService.updateEmpregado(empregado);
        return ResponseEntity.ok(empregado);
    }

    @DeleteMapping
    public ResponseEntity<Void> delete(@RequestParam Long id) {
        empregadoService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
