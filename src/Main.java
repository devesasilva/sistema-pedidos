import exceptions.ProdutoInvalidoException;
import exceptions.PedidoVazioException;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Produto> produtos = new ArrayList<>();
        Pedido pedido = new Pedido(1, produtos);


        // São vários trys pq se uma falhar, ele não impede os outros de serem incluidos no pedido

        try {
            Produto livro = new Produto(1, "Caça palavras", 25);
            pedido.adicionarProduto(livro);
        } catch (ProdutoInvalidoException e) {
            System.out.println(e.getMessage());
        }

        try {
            Produto lapis = new Produto(2, "Lápis", 9);
            pedido.adicionarProduto(lapis);
        } catch (ProdutoInvalidoException e) {
            System.out.println(e.getMessage());
        }

        try {
            Produto tinta = new Produto(3, "Tinta Guache", 101);
            pedido.adicionarProduto(tinta);
        } catch (ProdutoInvalidoException e) {
            System.out.println(e.getMessage());
        }

        try {
            pedido.listarProdutos();

            System.out.println("Total R$ " + pedido.calcularValorTotal());
            System.out.println(
                    "Existe produto acima de R$ 100? " + pedido.temProdutoComPrecoMaiorQue(100)
            );
        } catch (ProdutoInvalidoException e) {
            System.out.println("Erro ao cadastrar produto: " + e.getMessage());
        } catch (PedidoVazioException e) {
            System.out.println("Erro no pedido: " + e.getMessage());
        }
    }
}
