package br.com.sgc.service;

import br.com.sgc.model.Produto;

import java.util.ArrayList;
import java.util.List;

// Sua lógica de negócio aqui

/*
- regras de negócio
- validações
- integrações
- autenticação
- lógica do sistema
*/
public class ProdutoService {

    private List<Produto> produtos = new ArrayList<>();

    public void cadastrarProduto(Produto produto) {
        produtos.add(produto);
    }

    public void listarProdutos() {

        System.out.println(" ");
        System.out.println("====== LISTA DE PRODUTOS =====");

        for (Produto produto : produtos) {

            System.out.println("   Nome: " + produto.getNome());
            System.out.println("  Preço: " + produto.getPreco());
            System.out.println("Estoque: " + produto.getEstoque());
            System.out.println("------------------------------");
        }

        System.out.println(" ");
    }
}