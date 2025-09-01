package br.com.dio;

import br.com.dio.expcetion.AccountNotFoundException;
import br.com.dio.expcetion.NoFundsEnounghException;
import br.com.dio.model.AccountWallet;
import br.com.dio.model.Investment;
import br.com.dio.repository.AccountRepository;
import br.com.dio.repository.InvestmentRepository;

import java.net.CacheRequest;
import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Collectors;

import static java.time.temporal.ChronoUnit.SECONDS;

public class Main {

    private final static AccountRepository accountRepository = new AccountRepository();
    private final static InvestmentRepository investmentRepository = new InvestmentRepository();

    static Scanner input =new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("Olá seja bem vindo ao DIO bank");

        while(true){
            System.out.println("Selecione a operação desejada");
            System.out.println("1- Criar uma conta ");
            System.out.println("2- Criar uma investimento ");
            System.out.println("3- fazer um investimento ");
            System.out.println("4- Depositar na conta ");
            System.out.println("5- Sacar da conta");
            System.out.println("6- Trasnferencia entre contas");
            System.out.println("7- Investir ");
            System.out.println("8- Sacar Investimento");
            System.out.println("9- Listar contas");
            System.out.println("10- Listar Investimentos");
            System.out.println("11- Listar carteira de investimentos");
            System.out.println("12- Atualizar Investimentos");
            System.out.println("13- Historico de conta");
            System.out.println("14- Sair");
            var option = input.nextInt();

            switch (option){

                case 1-> createAccount();
                case 2-> createInvestment();
                case 3-> createWalletInvestment();
                case 4-> deposit();
                case 5-> withdraw();
                case 6-> transferToAccount();
                case 7-> incInvestment();
                case 8-> rescueInvestment();
                case 9-> accountRepository.list().forEach(System.out::println);
                case 10-> investmentRepository.list().forEach(System.out::println);
                case 11-> investmentRepository.listWallets().forEach(System.out::println);
                case 12-> {
                    investmentRepository.updateAmount();
                    System.out.println("Investimentos reajustados");
                }
                case 13-> checkHistory();
                case 14->System.exit(0);
                default->
                    System.out.println("Opção Invalida");

            }
        }
    }

    private static void createAccount(){
        System.out.println("Informe as chaves Pix(Separedas por ';' ");
        var pix = Arrays.stream(input.next().split(";")).toList();
        System.out.println("Informe o valor inicial de deposito");
        var amount = input.nextLong();
       var wallet =  accountRepository.create(pix, amount);
        System.out.println("Conta criada" + wallet);
    }

    private static void createInvestment(){
        System.out.println("Informe a taxa do invetimento");
        var tax = input.nextInt();
        System.out.println("Informe o valor inicial de deposito");
        var initialFunds = input.nextLong();
        var investment = investmentRepository.create(tax, initialFunds);
        System.out.println("Investimento criado" + investment);
    }

    private static void withdraw(){
        System.out.println("Informe a chave pix para saque: ");
        var pix = input.next();
        System.out.println("Informe o valor que será sacado: ");
        var amount = input.nextLong();
        try{
            accountRepository.withdraw(pix, amount);
        } catch (NoFundsEnounghException | AccountNotFoundException ex){
            System.out.println(ex.getMessage());
        }
    }


    private static void deposit(){
        System.out.println("Informe a chave pix para deposito: ");
        var pix = input.next();
        System.out.println("Informe o valor que será depositado: ");
        var amount = input.nextLong();
        try{
            accountRepository.deposit(pix, amount);
        } catch (AccountNotFoundException ex){
            System.out.println(ex.getMessage());
        }

    }

    private static void transferToAccount(){
        System.out.println("Informe a chave pix da conta de origem: ");
        var source = input.next();
        System.out.println("Informe a chave pix da conta de destino: ");
        var tanget = input.next();
        System.out.println("Informe o valor que será depositado: ");
        var amount = input.nextLong();
        try{
            accountRepository.transferMoney(source, tanget, amount);
        } catch (AccountNotFoundException ex){
            System.out.println(ex.getMessage());
        }
    }

    private static void createWalletInvestment(){
        System.out.println("Informe a chave pix da conta de origem: ");
        var pix = input.next();
        var account = accountRepository.findByPix(pix);
        System.out.println("Informe o identificador do investimento");
        var investmentId = input.nextInt();
        var investmentWallet = investmentRepository.initInvestment(account, investmentId);
        System.out.println("Conta do investimento criada" + investmentWallet);
    }

    private static void incInvestment(){
        System.out.println("Informe a chave pix para investimento: ");
        var pix = input.next();
        System.out.println("Informe o valor que será investido: ");
        var amount = input.nextLong();
        try{
            accountRepository.deposit(pix, amount);
        } catch (AccountNotFoundException ex){
            System.out.println(ex.getMessage());
        }
    }

    private static void rescueInvestment(){
        System.out.println("Informe a chave pix para resgate do investimento: ");
        var pix = input.next();
        System.out.println("Informe o valor que será sacado: ");
        var amount = input.nextLong();
        try{
            investmentRepository.withdraw(pix, amount);
        } catch (NoFundsEnounghException | AccountNotFoundException ex){
            System.out.println(ex.getMessage());
        }
    }

    private static void checkHistory(){
        System.out.println("Informe a chave pix para verificar o extrato");
        var pix = input.next();

        try {
            var wallet = accountRepository.findByPix(pix);
            var audit = wallet.getFinancialTransactions();

            var group = audit.stream()
                    .collect(Collectors.groupingBy(t -> t.createdAt().truncatedTo(SECONDS)));

            group.forEach((date, transactions) -> {
                System.out.println("Data: " + date);
                transactions.forEach(System.out::println);
            });

        } catch (AccountNotFoundException ex) {
            System.out.println(ex.getMessage());
        }
    }

    }


