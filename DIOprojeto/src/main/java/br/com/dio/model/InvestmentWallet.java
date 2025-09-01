package br.com.dio.model;

import java.time.OffsetDateTime;
import java.util.UUID;
import java.util.stream.Stream;

import static br.com.dio.model.BankService.INVESTMENT;

@lombok.ToString
@lombok.Getter
public class InvestmentWallet extends Wallet {

    private final Investment investment;
    private final AccountWallet account;

    public InvestmentWallet(Investment investment, AccountWallet account, final long amount) {
        super(INVESTMENT);
        this.investment = investment;
        this.account = account;
        // Transfere o dinheiro da conta para o investimento
        addMoney(account.reduceMoney(amount), INVESTMENT, "Investimento");
    }

    public void updateAmount(final long percent) {
        long amount = getFunds() * percent / 100;
        var history = new MoneyAudit(UUID.randomUUID(), service, "Rendimentos", OffsetDateTime.now());
        var money = Stream.generate(() -> new WalletMoney(history))
                .limit(amount)
                .toList();
        this.funds.addAll(money);
    }
}
