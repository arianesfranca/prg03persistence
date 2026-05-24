package br.com.ifba.curso.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import javax.persistence.*;

/**
 * Entidade JPA que representa um Curso.
 * @Data gera automaticamente getters, setters, toString, equals e hashCode.
 * @NoArgsConstructor gera o construtor sem argumentos.
 * @AllArgsConstructor gera o construtor com todos os argumentos.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "curso")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false, length = 100)
    private String nome;

    @Column(name = "descricao", length = 255)
    private String descricao;

    @Column(name = "quantidade")
    private Integer quantidade;

    @Column(name = "fornecedor", length = 100)
    private String fornecedor;

    // Lombok gera todos os getters, setters e toString automaticamente!
    // Não precisa mais escrever manualmente.
}