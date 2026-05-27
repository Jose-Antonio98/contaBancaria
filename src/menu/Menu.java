package menu;

import java.util.Scanner;

public class Menu {
    Scanner scanner = new Scanner(System.in);
    
    public void iniciar() {
        System.out.println("Bem-vindo ao sistema bancário Java!");
        System.out.println("Selecione uma das opções abaixo:");
        System.out.println("1. Criar Conta");
        System.out.println("2. Logar na Conta");
        System.out.println("3. Sair");

        while (true) {
            if (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
                scanner.next(); // Limpa a entrada inválida
                continue;
            }
            int option = scanner.nextInt();

            switch (option) {
                case 1:
                    String name = readNonEmptyString("Digite o nome do titular da conta:");


                    System.out.println("digite o cpf do titular da conta:");
                    if (!scanner.hasNext()) {
                        System.out.println("Entrada inválida. Por favor, digite um CPF.");
                        scanner.next(); // Limpa a entrada inválida
                        continue;
                    }
                    String cpf = scanner.next().trim();
                    System.out.println("Deseja depositar um valor inicial? (s/n)");
                    String depositOption = scanner.next().trim();
                    System.out.println("digite o saldo inicial da conta:");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Entrada inválida. Por favor, digite um valor numérico.");
                        scanner.next(); // Limpa a entrada inválida
                        continue;
                    }
                    double balance = scanner.nextDouble();
                    break;
                case 2:
                    //logarConta();
                    break;
                case 3:
                    System.out.println("Obrigado por usar o sistema bancário Java. Até logo!");
                    return;
                default:
                    System.out.println("Opção inválida. Por favor, tente novamente.");
            }
        }
    }

    private String readNonEmptyString(String message) {

    while (true) {

        System.out.println(message);

        String input = formatName(scanner.nextLine().trim());

        if (!input.isBlank()) {
            return input;
        }

        System.out.println("Entrada inválida.");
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
}
