package menu;

import java.util.Scanner;

import model.Conta;

public class Menu {
    Scanner scanner = new Scanner(System.in);
    private Conta account;

    public void iniciar() {
        System.out.println("Bem-vindo ao sistema bancário Java!");

        while (true) {
            System.out.println("1. Criar Conta");
            System.out.println("2. Logar na Conta");
            System.out.println("3. Sair");
            int option = requestOption("Digite o número da opção desejada: ", 3);

            switch (option) {
                case 1:
                    createAccount();
                    clearConsole();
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
        String name = readName("Digite o nome do titular da conta:");
        String cpf = readCpf("Digite o CPF do titular da conta:");
        System.out.println("Deseja depositar um valor inicial? (s/n)");
        char depositOption = scanner.next().trim().toLowerCase().charAt(0);
        scanner.nextLine(); // Consumir a nova linha após ler o char
        double balance;
        if (depositOption == 's') {
            balance = readDouble("Insira o valor do deposito: ");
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

        String cpf = readCpf("Digite o CPF para logar na conta:");
        if (!cpf.equals(account.getCpf())) {
            System.out.println("CPF não encontrado. Por favor, tente novamente.");
            return;
        }

        System.out.println("Login bem-sucedido!");
        // Aqui você pode adicionar opções para operações na conta
    }

    private String readName(String message) {

        while (true) {

            System.out.println(message);

            String input = scanner.nextLine().trim();

            if (!input.isBlank()) {
                return formatName(input);
            }

            System.out.println("Nome inválido.");
        }
    }

    private String readCpf(String message) {

        while (true) {

            System.out.println(message);

            String input = scanner.nextLine().trim();

            input = input.replaceAll("\\D", "");

            if (input.length() == 11) {
                return input;
            }

            System.out.println("CPF inválido.");
        }
    }

    private double readDouble(String message) {

        while (true) {

            System.out.println(message);

            if (scanner.hasNextDouble()) {

                double value = scanner.nextDouble();
                scanner.nextLine();

                return value;
            }

            System.out.println("Digite um valor numérico válido.");

            scanner.nextLine();
        }
    }

    private int requestOption(String message, int maxOption) {

        while (true) {

            System.out.println(message);

            if (scanner.hasNextInt()) {

                int value = scanner.nextInt();
                scanner.nextLine();

                if (value > 0 &&
                        value <= maxOption) {

                    return value;
                }
            } else {

                scanner.nextLine();
            }

            System.out.println(
                    "Digite uma opção válida.");
        }
    }

    private String formatName(String name) {
        String[] parts = name.trim().split("\\s+");
        StringBuilder formattedName = new StringBuilder();
        for (String part : parts) {
            formattedName.append(part.substring(0, 1).toUpperCase())
                    .append(part.substring(1).toLowerCase())
                    .append(" ");
        }
        return formattedName.toString().trim();
    }

    private void clearConsole() {

        try {

            Thread.sleep(4000);

        } catch (InterruptedException e) {

            System.out.println(
                    "Erro ao aguardar.");
        }

        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

}
