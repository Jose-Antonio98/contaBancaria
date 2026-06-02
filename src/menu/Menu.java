package menu;


import model.Conta;
import menu.util.Util;

public class Menu {
    
    private Conta account;
    private Util util = new Util();

    public void start() {
        System.out.println("Bem-vindo ao sistema bancário Java!");

        while (true) {
            System.out.println("1. Criar Conta");
            System.out.println("2. Logar na Conta");
            System.out.println("3. Sair");
            int option = util.requestOption("Digite o número da opção desejada: ", 3);

            switch (option) {
                case 1:
                    createAccount();
                    util.clearConsole();
                    break;
                case 2:
                    loginAccount();
                    break;
                case 3:
                    System.out.println("Obrigado por usar o sistema bancário Java. Até logo!");
                    return;
                default:
                    System.out.println("Opção inválida. Por favor, tente novamente.");
            }
        }
    }

    public void createAccount() {
        String name = util.readName("Digite o nome do titular da conta:");
        String cpf = util.readCpf("Digite o CPF do titular da conta:");
        System.out.println("Deseja depositar um valor inicial? (s/n)");
        char depositOption = util.readChar("Digite 's' para sim ou 'n' para não:");
        double balance;
        if (depositOption == 's') {
            balance = util.readDouble("Insira o valor do deposito: ");
            // Criar conta com saldo inicial
        } else {
            balance = 0.0;
        }

        account = new Conta(name, cpf, balance);
        System.out.println("Conta criada com sucesso!");
        System.out.println(account.accountInformation());
    }

    public void loginAccount() {
        if (account == null) {
            System.out.println("Nenhuma conta cadastrada. Por favor, crie uma conta primeiro.");
            return;
        }

        String cpf = util.readCpf("Digite o CPF para logar na conta:");
        if (!cpf.equals(account.getCpf())) {
            System.out.println("CPF não encontrado. Por favor, tente novamente.");
            return;
        }

        util.clearConsole();
        System.out.println("Login bem-sucedido!");
        MenuConta menuConta = new MenuConta();
        menuConta.start(account);
    }


}
