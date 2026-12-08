package Base;

import Base.Cliente.Carrinho.CarrinhoCompra;
import Base.Cliente.Cliente;
import Base.Loja.CriandoProdutos;
import Base.Loja.Estoque;

import java.util.Random;
import java.util.Scanner;

public class Main{

    static void mostrarOp(){
        System.out.println(
                "\n=== OPÇÔES - Carrinho ===\n" +
                "1 - Adicionar Produto\n" +
                "2 - Remover Produto\n" +
                "3 - Verificar Carrinho\n" +
                "0 - Encerrar Programa\n" +
                "=========================\n" +
                "\nSelecione uma opção:"
        );
    }

    public static void main(String[] arg){

        CriandoProdutos.montarEstoque();

        Cliente cliente = new Cliente("Cliente", 21);

        Scanner scanner = new Scanner(System.in);

        int op;

        do{

            mostrarOp();
            op = Integer.parseInt(scanner.nextLine());

            switch (op){
                case 1 -> {

                    Estoque.listarProdutos();

                    System.out.println("Nome do Produto: ");
                    String nameProduto = scanner.nextLine();
                    System.out.println("Quantidade que deseja: ");
                    int qtdPRoduto = Integer.parseInt(scanner.nextLine());

                    cliente.adicionarProdutoCarrinho(nameProduto, qtdPRoduto);
                }
                case 2 ->{

                    if (!cliente.verificarCarrinho()){
                       break;
                    }

                    System.out.println("Nome do Produto que deseja excluir do carrinho: ");
                    String nameProduto = scanner.nextLine();

                    cliente.removerProdutoCarrinho(nameProduto);
                }

                case 3 ->cliente.verificarCarrinho();
                case 0 -> System.out.println("Programa encerrado.");
            }

        }while(op != 0);
        scanner.close();



    }

}
