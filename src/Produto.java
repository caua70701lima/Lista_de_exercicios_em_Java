public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public double calcularEstoque(){
        return this.preco * this.quantidade;
    }

    public String exibirProduto(){
        return this.nome + " - " + this.preco + " - " + this.quantidade + " - Valor em estoque: " + this.calcularEstoque();
    }

    public static void main() {
        Produto mouse = new Produto("Deluxe M900 Mini Pro", 270.00, 5);
        System.out.println(mouse.exibirProduto());
        Produto fone = new Produto("KZ EDX PRO", 75.00, 12);
        System.out.println(fone.exibirProduto());
    }
}
