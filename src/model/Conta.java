package model;

public class Conta implements Titular {
    private String name;
    private String cpf;
    private double balance;
    private double specialLimit;

    private static final double MIN_SPECIAL_LIMIT = 50.0;
    private static final double SPECIAL_LIMIT_RATE = 0.5;

    // Construtor
    public Conta(String name, String cpf, double balance) {
       
        validateName(name);
        validateCpf(cpf);

        this.name = name;
        this.cpf = cpf;
        this.balance = balance;

        setSpecialLimit();
    }

   
    // Getters e Setters
    @Override
    public String getNome() {

        return name;
    }

    @Override
    public void setNome(String name) {
       
        validateName(name);
        this.name = name;
    }

    @Override
    public String getCpf() {

        return cpf;
    }

    @Override
    public void setCpf(String cpf) {
       
        validateCpf(cpf);
        this.cpf = normalizeCpf(cpf);
    }

    public double getBalance() {

        return balance;
    }

    private void setBalance(double balance) {

        this.balance = balance;
    }

    public double getSpecialLimit() {

        return specialLimit;
    }

    private void setSpecialLimit() {

        if (balance <= 500) {

            this.specialLimit = MIN_SPECIAL_LIMIT;

        } else {

            this.specialLimit = balance * SPECIAL_LIMIT_RATE;
        }
    }


    // Métodos
    public void deposit (double amount) {

        if (amount <= 0) {

            throw new IllegalArgumentException("O valor do depósito deve ser positivo.");
        }
        setBalance(this.balance + amount);
    }

    public void checkBalance() {
        System.out.println("Seu saldo atual é: " + this.balance);
    }

    public void checkSpecialLimit() {
        System.out.println("Seu limite especial é: " + this.specialLimit);
    }

    public void accountInformation() {
        System.out.println("Titular: " + this.name);
        System.out.println("CPF: " + this.cpf);
        System.out.println("Saldo: " + this.balance);
        System.out.println("Limite Especial: " + this.specialLimit);
    }

    // Validações
    private void validateName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("O nome do titular não pode ser vazio.");
        }
    }


    private void validateCpf(String cpf) {

        if (cpf == null || cpf.isBlank()) {
            throw new IllegalArgumentException(
                    "CPF inválido"
            );
        }

        cpf = normalizeCpf(cpf);

        if (cpf.length() != 11) {
            throw new IllegalArgumentException(
                    "CPF deve ter 11 números"
            );
        }
    }

    private String normalizeCpf(String cpf) {
    return cpf.replaceAll("\\D", "");
    }  
}
