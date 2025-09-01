package br.com.dio.model;

import lombok.Getter;

import java.util.List;

import static br.com.dio.model.BankService.ACCOUNT;

@Getter
public class AccountWallet extends Wallet {

    private final List<String> pix;

    public AccountWallet(final List<String> pix) {
        super(ACCOUNT);
        this.pix = pix;
    }

    public AccountWallet(final long amount, List<String> pix) {
        super(ACCOUNT);
        this.pix = pix;
        addMoney(amount, ACCOUNT, "Valor de criação da conta");
    }

    public void addMoney(final long amount, final BankService service, final String description) {
        var money = generateMoney(amount, description);
        this.funds.addAll(money);
    }

    public long reduceMoney(final long amount) {
        return super.reduceMoney(amount);
    }
}
