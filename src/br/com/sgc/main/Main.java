package br.com.sgc.main;

import br.com.sgc.model.Produto;
import br.com.sgc.service.ProdutoService;

public class Main {
    public static void main(String[] args) {

        ProdutoService produtoService = new ProdutoService();

        Produto produto1 = new Produto(
                "Notebook Gamer",
                4500.00,
                10);

        Produto produto2 = new Produto(
                "Mouse RGB",
                150.00,
                25);

        produtoService.cadastrarProduto(produto1);
        produtoService.cadastrarProduto(produto2);

        produtoService.listarProdutos();

    }
}