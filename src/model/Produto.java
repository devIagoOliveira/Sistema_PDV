package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Produto {

    private String codigo;
    private String nome;
    private Integer estoque;
    private Double preco;
    private List<CodigoBarras> codigoBarras;

    public Produto(String nome, Integer estoque, Double preco) {
        this.codigo = UUID.randomUUID().toString();
        this.nome = nome;
        this.estoque = estoque;
        this.preco = preco;
        this.codigoBarras = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getEstoque() {
        return estoque;
    }

    public void setEstoque(Integer estoque) {
        this.estoque = estoque;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public List<CodigoBarras> getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigosBarra(List<CodigoBarras> codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Produto produto = (Produto) o;
        return Objects.equals(codigo, produto.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(codigo);
    }

    @Override
    public String toString() {
        return "Código = " + codigo +
                "\nNome = " + nome +
                "\nEstoque = " + estoque +
                "\nPreço = R$" + preco +
                "\n" + codigoBarras;
    }

    public void adicionarCodigoBarras(String codigo, int quantidade){
        this.codigoBarras.add(new CodigoBarras(codigo, quantidade));
    }
}
