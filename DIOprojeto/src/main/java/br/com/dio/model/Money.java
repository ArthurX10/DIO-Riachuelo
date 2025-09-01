package br.com.dio.model;

import lombok.Getter;
import lombok.ToString;
import java.util.ArrayList;
import java.util.List;

@ToString
@Getter
public class Money {

    private final List<MoneyAudit> history = new ArrayList<>();

    public Money() {}

    public Money(final MoneyAudit history){
        if(history != null) {
            this.history.add(history);
        }
    }

    public void addHistory(final MoneyAudit history){
        if(history != null) {
            this.history.add(history);
        }
    }
}
