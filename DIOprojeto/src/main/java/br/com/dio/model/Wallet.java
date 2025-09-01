package br.com.dio.model;

import lombok.Getter;
import lombok.ToString;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

@ToString
public abstract class Wallet {

    @Getter
    private final BankService service;

    protected final List<WalletMoney> funds;

    public Wallet(BankService serviceType) {
        this.service = serviceType;
        this.funds = new ArrayList<>();
    }

    protected List<WalletMoney> generateMoney(final long amount, final String description) {
        var history = new MoneyAudit(UUID.randomUUID(), service, description, OffsetDateTime.now());
        return Stream.generate(() -> new WalletMoney(history)).limit(amount).toList();
    }

    public long getFunds() {
        return funds.size();
    }

    public void addMoney(final List<WalletMoney> money, final BankService service, final String description) {
        var history = new MoneyAudit(UUID.randomUUID(), service, description, OffsetDateTime.now());
        money.forEach(m -> m.addHistory(history));
        this.funds.addAll(money);
    }

    public List<WalletMoney> reduceMoney(final long amount) {
        List<WalletMoney> toRemove = new ArrayList<>();
        for (int i = 0; i < amount; i++) {
            toRemove.add(this.funds.remove(0));
        }
        return toRemove;
    }

    public List<MoneyAudit> getFinancialTransactions() {
        return funds.stream()
                .flatMap(m -> m.getHistory().stream())
                .toList();
    }
}
