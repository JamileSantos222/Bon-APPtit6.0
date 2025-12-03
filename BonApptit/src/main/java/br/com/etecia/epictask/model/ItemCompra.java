package br.com.etecia.epictask.model;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "itens_compras")
public class ItemCompra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private int quantidade;

    // NOVOS CAMPOS
    private Double precoUnitario;

    private String categoria;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataCompra;

    private boolean comprado = false;

    @ManyToOne
    @JoinColumn(name = "lista_id")
    private ListaCompras lista;
}
