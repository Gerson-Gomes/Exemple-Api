package com.example.exempleinc.Controller;


import com.example.exempleinc.Model.Setor;
import com.example.exempleinc.Service.SetorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/setor")
@RequiredArgsConstructor
public class SetorController {

    private final SetorService setorService;


    @PostMapping
    public ResponseEntity<Setor> save(@RequestBody Setor setor) {
        setorService.createSetor(setor);
        return ResponseEntity.ok().build();
    }


    @GetMapping("/{sectorId}")
    public ResponseEntity<Setor> findById(@PathVariable Long sectorId) {
        return ResponseEntity.ok(setorService.findBySectorId(sectorId));
    }

    @PutMapping
    public ResponseEntity update(@RequestBody Setor setor) {
        setorService.saveSetor(setor);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity upateById(@PathVariable Long id, @RequestBody Setor setor) {
        setorService.saveSetorById(id, setor);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping
    public ResponseEntity delete(@RequestParam Long id) {
        setorService.deleteSetorById(id);
        return ResponseEntity.ok().build();
    }
    public ResponseEntity deleteByNome(@RequestParam String nome) {
        setorService.deleteSetorByNome(nome);
        return ResponseEntity.ok().build();
    }


}
