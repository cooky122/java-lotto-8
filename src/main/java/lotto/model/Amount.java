package lotto.model;

public class Amount {

    private final int TICKET_PRICE = 1000;

    private final int amount;

    public Amount(int amount) {
        validate(amount);
        this.amount = amount;
    }

    private void validate(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입금액은 0보다 커야 합니다.");
        }

        if (amount % TICKET_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입금액은 1000원 단위여야 합니다.");
        }
    }

    public int getAmount() {
        return amount;
    }

    public int getTicketCount() {
        return amount / TICKET_PRICE;
    }
}
