package dut.pd3;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@ToString
@AllArgsConstructor
public class Transaction {
    private final LocalDate date;
    private final double amount;
    private final String description;

    public boolean isExpense() {
        return amount < 0;
    }
}
