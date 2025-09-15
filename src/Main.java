import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PilhaDePratos pilhaDePratos = new PilhaDePratos(10);
        boolean rodando = true;
        Scanner sc = new Scanner(System.in);

        while (rodando) {
            System.out.println("\nEMPILHADOR DE PRATOS, SELECIONE UMA OPÇÃO");
            System.out.println("1 - Empilhar 5 pratos");
            System.out.println("2 - Remover 2 pratos");
            System.out.println("3 - Exibir topo");
            System.out.println("4 - Eibir estado da pilha");
            System.out.println("0 - SAIR");
            int opcao = sc.nextInt();

            switch (opcao){
                case (1):
                    pilhaDePratos.adicionarPratos(5);
                    System.out.println("5 pratos adicionados à pilha");
                    break;
                case (2):
                    //pilhaDePratos.remover();
                    pilhaDePratos.removerPratos(2);
                    System.out.println("2 pratos removidos");
                    break;
                case (3):
                    System.out.println("Prato no topo da pilha: " +pilhaDePratos.peek());
                    break;
                case (4):
                    System.out.println("Quantidade de pratos: " +pilhaDePratos.tamanho());
                    break;
                case(0):
                    System.out.println("Saindo... ");
                    rodando = false;
                    break;
                default:
                    System.out.println("Erro, selecione uma opção válida");
            }

        }
    }
}