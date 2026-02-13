import exceptions.PedidoVazioException;
import exceptions.ProdutoInvalidoException;

import java.util.List;

public class Pedido {
    private int numero;
    private List<Produto> produtos;

    public Pedido(int numero, List<Produto> produtos) {
        if (produtos == null){
            throw new IllegalArgumentException("A lista de produtos não pode ser nula!");
        }
        this.numero = numero;
        this.produtos = produtos;
    }

    public void adicionarProduto(Produto produto){
        if (produto == null) {
            throw new IllegalArgumentException("O produto não pode ser nulo!");
        }
            produtos.add(produto);
    }


    public double calcularValorTotal(){
        if (produtos.isEmpty()) {
            throw new PedidoVazioException("Pedido vazio! Não é possível calcular o total de um pedido vazio.");
        }

        return produtos.stream()
                .mapToDouble(Produto::getPreco)
                .sum();
    }
    public void listarProdutos(){
        if (produtos.isEmpty()) {
            throw new PedidoVazioException("Pedido vazio! Não é possível listar um pedido sem produtos.");
        }
        for (Produto produto: produtos) {
            System.out.printf("- %s | R$ %.2f\n", produto.getNome(), produto.getPreco());
        }

    }

    public boolean temProdutoComPrecoMaiorQue(double valor) {
        return produtos.stream()
                .anyMatch(produto -> produto.getPreco() > valor);
    }
}

