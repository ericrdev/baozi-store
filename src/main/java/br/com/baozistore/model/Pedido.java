package br.com.baozistore.model;

import jakarta.persistence.*;

@Entity
public class Pedido {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private Long clienteId; private Long produtoId; private Integer quantidade;
    public Pedido() {}
    public Long getId() { return id; } public Long getClienteId() { return clienteId; } public void setClienteId(Long v) { clienteId = v; }
    public Long getProdutoId() { return produtoId; } public void setProdutoId(Long v) { produtoId = v; }
    public Integer getQuantidade() { return quantidade; } public void setQuantidade(Integer v) { quantidade = v; }
}
