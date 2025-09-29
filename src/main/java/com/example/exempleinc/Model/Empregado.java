package com.example.exempleinc.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "empregados")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Empregado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name= "nome", nullable = false, length = 50)
    private String nome;

    @Column(name = "CPF", nullable = false, length = 11, unique = true)
    private String cpf;

    @Column(name = "Salario",length = 10,scale = 2)
    private BigDecimal salario;

    @Column(name="Setor",length = 50)
    private String setor;

}
