package repository;

import model.CodigoBarras;
import model.Produto;
import view.EntradaDados;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;

public class ProdutoRepository {

    Produto produto;
    List<Produto> listProduto = new ArrayList<>();

    public void criarProduto() {
        try {
            String nome = EntradaDados.lerTexto("Insira o nome do produto:");
            int estoque = EntradaDados.lerInteiro("Quantidade de estoque inicial:");
            double preco = EntradaDados.lerDouble("Informe o preço:");
            String codigo = EntradaDados.lerTexto("Insira o código de barras:");
            int qtdEmbalagem = EntradaDados.lerInteiro("Insira a quantidade desta embalagem:");
            produto = new Produto(nome, estoque, preco);
            produto.adicionarCodigoBarras(codigo,qtdEmbalagem);
            char escolha = EntradaDados.lerChar("Terá outra embalagem? (S/N)");
            while (escolha == 'S'){
                codigo = EntradaDados.lerTexto("Insira o código de barras:");
                qtdEmbalagem = EntradaDados.lerInteiro("Insira a quantidade desta embalagem:");
                produto.adicionarCodigoBarras(codigo,qtdEmbalagem);
                escolha = EntradaDados.lerChar("Terá outra embalagem? (S/N)");
            }
            listProduto.add(produto);
        } catch (InputMismatchException e) {
            System.out.println("Dados inválidos! Insira novamente");
        }
    }

    public List<Produto> findAllProduct(){
        return listProduto;
    }
}
