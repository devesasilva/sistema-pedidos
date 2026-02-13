import exceptions.ProdutoInvalidoException;

public class Produto {
    private int id;
    private String nome;
    private double preco;

    public Produto(int id, String nome, double preco) {
        if (preco <= 0) {
            throw new ProdutoInvalidoException("Preço dos produtos devem ser maiores que R$ 0");
        }
        if (!nome.matches("[a-zA-ZÀ-ú ]+")) {
            throw new ProdutoInvalidoException("Produtos não devem ser salvos com números ou caracteres especiais!");
        }
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }



    public int getId() {return id;}

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
}
