package com.example.exempleinc.Model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "setor")
public class Setor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sectorId;
    @Column(unique = true, length = 50)
    private  String nome;
    @Column(length = 6)
    private Integer numeroDeMembros;

}
