package Base;

import Base.Cliente.Cliente;
import Base.Loja.CriandoProdutos;
import Base.Loja.Estoque;

import java.util.Scanner;

public class Main{

    static void mostrarOp(){
        System.out.println("" +
                "=== OPÇÔES - Carrinho ===\n" +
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

        int op = -1;

        do{

            mostrarOp();

            Scanner scanner = new Scanner(System.in);
            op = scanner.nextInt();

            switch (op){
                case 1 -> {

                    String nameProduto = scanner.nextLine();
                    int qtdPRoduto = scanner.nextInt();

                    cliente.adicionarProdutoCarrinho(nameProduto, qtdPRoduto);
                }
                case 2 ->{

                    String nameProduto = scanner.nextLine();

                    cliente.removerProdutoCarrinho(nameProduto);
                }

                case 3 ->{
                    cliente.verificarCarrinho();
                }

                case 0 -> {
                    System.out.println("Programa encerrado.");
                    scanner.close();
                }
            }
        }while(op != 0);



    }

}
