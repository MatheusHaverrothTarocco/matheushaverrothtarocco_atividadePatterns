import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("     BEM-VINDO AO BANCO FACTORY METHOD    ");
        System.out.println("==========================================\n");

        // Dados pessoais
        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.print("Digite seu CPF: ");
        String cpf = sc.nextLine();

        // Escolha do tipo de conta
        System.out.println("\nEscolha o tipo de conta:");
        System.out.println("1 - Conta Corrente  (limite de R$ 500,00 extra)");
        System.out.println("2 - Conta Poupanca  (rendimento de 0,5% ao mes)");
        System.out.println("3 - Conta Investimento (taxa de 2% por deposito)");
        System.out.print("\nOpcao: ");
        int tipo = Integer.parseInt(sc.nextLine());

        ContaFactory factory;
        switch (tipo) {
            case 2: factory = new ContaPoupancaFactory(); break;
            case 3: factory = new ContaInvestimentoFactory(); break;
            default: factory = new ContaCorrenteFactory(); break;
        }

        // Senha
        System.out.print("\nCrie sua senha (4 digitos): ");
        String senha = sc.nextLine();
        System.out.print("Confirme sua senha: ");
        String confirma = sc.nextLine();

        if (!senha.equals(confirma)) {
            System.out.println("\nSenhas nao conferem. Encerrando.");
            return;
        }

        // Cria a conta
        System.out.println();
        Conta conta = factory.abrirConta(nome);
        System.out.println("CPF cadastrado: " + cpf);
        System.out.println("Conta criada com sucesso!\n");

        // Menu principal
        boolean rodando = true;
        while (rodando) {
            System.out.println("------------------------------------------");
            System.out.println("O que deseja fazer?");
            System.out.println("1 - Ver saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            if (conta instanceof ContaPoupanca) {
                System.out.println("4 - Aplicar rendimento");
            }
            System.out.println("0 - Sair");
            System.out.print("\nOpcao: ");
            int op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1:
                    System.out.println();
                    conta.exibirSaldo();
                    System.out.println();
                    break;
                case 2:
                    System.out.print("Valor para depositar: R$ ");
                    double dep = Double.parseDouble(sc.nextLine());
                    System.out.println();
                    conta.depositar(dep);
                    System.out.println();
                    break;
                case 3:
                    System.out.print("Valor para sacar: R$ ");
                    double saq = Double.parseDouble(sc.nextLine());
                    System.out.println();
                    conta.sacar(saq);
                    System.out.println();
                    break;
                case 4:
                    if (conta instanceof ContaPoupanca) {
                        System.out.println();
                        ((ContaPoupanca) conta).aplicarRendimento();
                        System.out.println();
                    }
                    break;
                case 0:
                    System.out.println("\nAte logo, " + nome + "!");
                    rodando = false;
                    break;
                default:
                    System.out.println("Opcao invalida.\n");
            }
        }

        sc.close();
    }
}
