package controller;

import service.Loja;
import model.Produto;
import java.util.List;

public class LojaController {
    private Loja loja;

    // 🔹 Aplicando o padrão GRASP: CONTROLLER
    // O Controller é responsável por receber as solicitações (simulando interface)
    // e coordenar as ações da aplicação, chamando os métodos da classe Loja.
    public LojaController() {
        this.loja = new Loja();
    }

    public void cadastrarProduto(String nome, double preco) {
        loja.adicionarProduto(nome, preco);
    }

    public void listarProdutos() {
        List<Produto> produtos = loja.getProdutos();
        for (Produto p : produtos) {
            System.out.println(p);
        }
    }
}
