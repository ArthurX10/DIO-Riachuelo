package br.com.dio.repository;

import br.com.dio.expcetion.AccountNotFoundException;
import br.com.dio.expcetion.PixInUserException;
import br.com.dio.model.AccountWallet;

import java.util.ArrayList;
import java.util.List;

import static br.com.dio.repository.CommonsRepository.checkFundsForTransaction;

public class AccountRepository {

    private final List<AccountWallet> accounts = new ArrayList<>();

    // Cria uma nova conta com chaves PIX
    public AccountWallet create(final List<String> pix, final long initialFunds) {
        var pixInUse = accounts.stream().flatMap(a -> a.getPix().stream()).toList();
        for (var p : pix) {
            if (pixInUse.contains(p)) {
                throw new PixInUserException("O pix " + p + " já está em uso");
            }
        }

        var newAccount = new AccountWallet(initialFunds, pix);
        accounts.add(newAccount);
        return newAccount;
    }

    // Deposita na conta
    public void deposit(final String pix, final long fundsAmount) {
        var target = findByPix(pix);
        target.addMoney(fundsAmount, "Depósito");
    }

    // Retira dinheiro da conta
    public long withdraw(final String pix, final long amount) {
        var source = findByPix(pix);
        checkFundsForTransaction(source, amount);
        source.reduceMoney(amount); // apenas remove o dinheiro
        return amount;              // retorna o valor sacado
    }

    // Transferência entre contas
    public void transferMoney(final String sourcePix, final String targetPix, final long amount) {
        var source = findByPix(sourcePix);
        checkFundsForTransaction(source, amount);
        var target = findByPix(targetPix);
        target.addMoney(source.reduceMoney(amount), "Transferência de " + sourcePix + " para " + targetPix);
    }

    // Busca conta pelo PIX
    public AccountWallet findByPix(final String pix) {
        return accounts.stream()
                .filter(a -> a.getPix().contains(pix))
                .findFirst()
                .orElseThrow(() -> new AccountNotFoundException(
                        "A conta com a chave Pix " + pix + " não existe"));
    }

    // Lista todas as contas
    public List<AccountWallet> list() {
        return this.accounts;
    }
}
