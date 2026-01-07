package view;

import model.Produto;
import repository.ProdutoRepository;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        /*
        Produto produto = new Produto("Coca-Cola LATA", 50, 2.50);
        produto.adicionarCodigoBarras("7894900010015", 1);
        produto.adicionarCodigoBarras("7894900018134", 12); */

        ProdutoRepository p = new ProdutoRepository();

        p.criarProduto();
        System.out.println(p.findAllProduct());


    }
}
