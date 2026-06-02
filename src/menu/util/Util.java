package menu.util;

import java.util.Scanner;

public class Util {

    Scanner scanner = new Scanner(System.in);
    
    public String readName(String message) {

        while (true) {

            System.out.println(message);

            String input = scanner.nextLine().trim();

            if (!input.isBlank()) {
                return formatName(input);
            }

            System.out.println("Nome inválido.");
        }
    }

    public String readCpf(String message) {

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

    public double readDouble(String message) {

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

    public char readChar(String message) {

    while (true) {

        System.out.println(message);

        String input =
            scanner.nextLine()
                   .trim()
                   .toLowerCase();

        if (!input.isEmpty()) {
            return input.charAt(0);
        }

        System.out.println("Digite uma opção válida.");
    }
}

    public int requestOption(String message, int maxOption) {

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

    public String formatName(String name) {
        String[] parts = name.trim().split("\\s+");
        StringBuilder formattedName = new StringBuilder();
        for (String part : parts) {
            formattedName.append(part.substring(0, 1).toUpperCase())
                    .append(part.substring(1).toLowerCase())
                    .append(" ");
        }
        return formattedName.toString().trim();
    }

    public void clearConsole() {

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
