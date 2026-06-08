import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("    BANCO STRATEGY - Abertura de Conta   ");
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

        System.out.println("\nEscolha o tipo de conta:");
        System.out.println("1 - Corrente      (R$12,00/mes + 2% por saque)");
        System.out.println("2 - Poupanca      (rendimento 0,5% - sem taxa)");
        System.out.println("3 - Premium       (R$35,00/mes + 2% cashback)");
        System.out.println("4 - Universitaria (isenta de taxas)");
        System.out.print("\nOpcao: ");
        int tipo = Integer.parseInt(sc.nextLine());

        TaxaStrategy strategy = criarStrategy(tipo, sc);
        Conta conta = new Conta(nome, cpf, strategy);

        System.out.println("\n==========================================");
        System.out.println("         CONTA ABERTA COM SUCESSO!");
        System.out.println("==========================================");
        conta.exibirDetalhes();
        System.out.println("==========================================\n");

        boolean rodando = true;
        while (rodando) {
            System.out.println("------------------------------------------");
            System.out.println("1 - Ver detalhes");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Mudar tipo de conta");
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
                    conta.depositar(Double.parseDouble(sc.nextLine()));
                    System.out.println();
                    break;
                case 3:
                    System.out.print("Valor para sacar: R$ ");
                    conta.sacar(Double.parseDouble(sc.nextLine()));
                    System.out.println();
                    break;
                case 4:
                    System.out.println("Escolha o novo tipo:");
                    System.out.println("1 - Corrente");
                    System.out.println("2 - Poupanca");
                    System.out.println("3 - Premium");
                    System.out.println("4 - Universitaria");
                    System.out.print("\nOpcao: ");
                    int novoTipo = Integer.parseInt(sc.nextLine());
                    System.out.println();
                    conta.mudarTipoConta(criarStrategy(novoTipo, sc));
                    System.out.println();
                    break;
                case 0:
                    System.out.println("Ate logo, " + conta.getTitular() + "!");
                    rodando = false;
                    break;
                default:
                    System.out.println("Opcao invalida.\n");
            }
        }

        sc.close();
    }

    private static TaxaStrategy criarStrategy(int tipo, Scanner sc) {
        switch (tipo) {
            case 2: return new TaxaContaPoupanca();
            case 3: return new TaxaContaPremium();
            case 4: return new TaxaContaUniversitaria();
            default: return new TaxaContaCorrente();
        }
    }
}
