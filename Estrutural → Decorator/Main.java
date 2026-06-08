import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("   BANCO DECORATOR - Abrir Conta         ");
        System.out.println("==========================================\n");

        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.print("Digite seu CPF : ");
        String cpf = sc.nextLine();

        System.out.print("Crie uma senha : ");
        String senha = sc.nextLine();
        System.out.print("Confirme senha : ");
        String confirma = sc.nextLine();

        if (!senha.equals(confirma)) {
            System.out.println("\nSenhas nao conferem. Encerrando.");
            return;
        }

        // Tipo base da conta
        System.out.println("\nEscolha o tipo base da conta:");
        System.out.println("1 - Conta Corrente");
        System.out.println("2 - Conta Poupanca");
        System.out.print("\nOpcao: ");
        int tipoBase = Integer.parseInt(sc.nextLine());
        String tipoNome = tipoBase == 2 ? "Conta Poupanca" : "Conta Corrente";

        ContaBase contaBase = new ContaBase(nome, tipoNome);
        Conta conta = contaBase;

        // Serviços adicionais (Decorator)
        System.out.println("\n--- Servicos adicionais (decorators) ---");

        System.out.print("Adicionar Seguro Bancario? (+R$15/mes) [s/n]: ");
        if (sc.nextLine().equalsIgnoreCase("s")) {
            conta = new SeguroDecorator(conta);
        }

        System.out.print("Adicionar Cashback 1.5%?   (+R$20/mes) [s/n]: ");
        if (sc.nextLine().equalsIgnoreCase("s")) {
            conta = new CashbackDecorator(conta);
        }

        System.out.print("Adicionar Cartao de Credito?(+R$25/mes) [s/n]: ");
        if (sc.nextLine().equalsIgnoreCase("s")) {
            System.out.print("  Informe o limite do cartao: R$ ");
            double limite = Double.parseDouble(sc.nextLine());
            conta = new CartaoCreditoDecorator(conta, limite);
        }

        System.out.println("\n==========================================");
        System.out.println("          CONTA ABERTA COM SUCESSO!");
        System.out.println("==========================================");
        conta.exibirDetalhes();
        System.out.println("==========================================\n");

        // Menu
        boolean rodando = true;
        while (rodando) {
            System.out.println("------------------------------------------");
            System.out.println("1 - Ver detalhes da conta");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("0 - Sair");
            System.out.print("\nOpcao: ");
            int op = Integer.parseInt(sc.nextLine());
            System.out.println();

            switch (op) {
                case 1:
                    conta.exibirDetalhes();
                    System.out.println();
                    break;
                case 2:
                    System.out.print("Valor para depositar: R$ ");
                    contaBase.depositar(Double.parseDouble(sc.nextLine()));
                    System.out.println();
                    break;
                case 3:
                    System.out.print("Valor para sacar: R$ ");
                    contaBase.sacar(Double.parseDouble(sc.nextLine()));
                    System.out.println();
                    break;
                case 0:
                    System.out.println("Ate logo, " + nome + "!");
                    rodando = false;
                    break;
                default:
                    System.out.println("Opcao invalida.\n");
            }
        }

        sc.close();
    }
}
