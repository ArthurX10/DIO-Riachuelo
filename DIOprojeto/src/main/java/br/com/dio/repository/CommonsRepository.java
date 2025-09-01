package br.com.dio.repository;

import br.com.dio.expcetion.NoFundsEnounghException;
import br.com.dio.model.*;
import lombok.NoArgsConstructor;

import java.util.stream.Collectors;
import java.util.stream.Stream;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

import static br.com.dio.model.BankService.ACCOUNT;
import static lombok.AccessLevel.PRIVATE;

@NoArgsConstructor(access = PRIVATE)
public final class CommonsRepository {

    public static void checkFundsForTransaction(final Wallet source, final long account){
        if(source.getFunds() < account){
            throw new NoFundsEnounghException("Sua conta não tem dinheiro o suficiente para relizar essa trasação");
        }
    }
    public static List<Money> genereteMoney(final UUID transactionId, final long funds, final String description){
        var history = new MoneyAudit(transactionId, ACCOUNT,description, OffsetDateTime.now());
        return Stream.generate(() -> new Money(history))
                .limit(funds)
                .collect(Collectors.toList());
    }

}
