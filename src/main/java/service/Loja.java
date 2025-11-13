package service;

import model.Produto;
import java.util.ArrayList;
import java.util.List;

public class Loja {
    private List<Produto> produtos = new ArrayList<>();

    // 🔹 Aplicando o padrão GRASP: CREATOR
    // A classe Loja é responsável por criar objetos Produto, pois ela usa diretamente esses objetos e controla seu ciclo de vida.
    public void adicionarProduto(String nome, double preco) {
        Produto p = new Produto(nome, preco);
        produtos.add(p);
    }

    public List<Produto> getProdutos() {
        return produtos;
    }
}
