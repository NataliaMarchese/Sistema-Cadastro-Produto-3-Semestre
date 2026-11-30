package flamingo.aprendendo.basico.SistemaCadastroProdutos.Test;

import flamingo.aprendendo.basico.SistemaCadastroProdutos.Dominio.Produto;

public class ProdutoTest01 {

    public static void main(String[] args) {


        Produto produto01 = new Produto();
        Produto produto02 = new Produto();


        produto01.setNome("Teclado");
        produto01.setPreco(150.00);
        produto01.setQuantidade(5);


        produto02.setNome("Mouse");
        produto02.setPreco(80.00);
        produto02.setQuantidade(10);


        System.out.println("========== PRODUTO 01 ==========");
        System.out.println("Nome: " + produto01.getNome());
        System.out.println("Preço: R$ " + produto01.getPreco());
        System.out.println("Quantidade: " + produto01.getQuantidade());
        System.out.println("Valor do estoque: R$ " +
                produto01.calcularValorEstoque());


        System.out.println("\n========== PRODUTO 02 ==========");
        System.out.println("Nome: " + produto02.getNome());
        System.out.println("Preço: R$ " + produto02.getPreco());
        System.out.println("Quantidade: " + produto02.getQuantidade());
        System.out.println("Valor do estoque: R$ " +
                produto02.calcularValorEstoque());


        System.out.println("\n========== TESTANDO VALIDAÇÕES ==========");

        produto01.setPreco(-500);
        produto02.setQuantidade(-10);


        System.out.println("Preço do teclado: R$ " +
                produto01.getPreco());

        System.out.println("Quantidade do mouse: " +
                produto02.getQuantidade());


        System.out.println("\n========== ADICIONANDO ESTOQUE ==========");

        produto01.adicionarEstoque(3);

        System.out.println("Nova quantidade do teclado: " +
                produto01.getQuantidade());

        System.out.println("Novo valor do estoque: R$ " +
                produto01.calcularValorEstoque());


    }
}