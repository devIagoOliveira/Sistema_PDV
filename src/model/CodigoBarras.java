package model;

import java.util.Objects;
import java.util.UUID;

public class CodigoBarras {

    private String codigo;
    private Integer quantidade;

    public CodigoBarras(String codigo, Integer quantidade) {
        this.codigo = codigo;
        this.quantidade = quantidade;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        CodigoBarras that = (CodigoBarras) o;
        return Objects.equals(codigo, that.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(codigo);
    }

    @Override
    public String toString() {
        return  "Código = " + codigo +
                " - Embalagem = " + quantidade + "\n";
    }
}
