package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import lotto.model.Amount;
import lotto.model.Lotto;

public class Input {
    public Amount readPurchaseAmount() {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String purchaseAmountInput = Console.readLine();

                int amount = Integer.parseInt(purchaseAmountInput);

                return new Amount(amount);

            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 구입금액은 숫자를 입력해야 합니다.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public Lotto readWinningNumber() {
        while (true) {
            try {
                System.out.println("당첨 번호를 입력해 주세요.");
                String winningNumbersInput = Console.readLine();

                List<Integer> winningNumbers = Arrays.stream(winningNumbersInput.split(","))
                        .map(Integer::parseInt)
                        .toList();

                return new Lotto(winningNumbers);

            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 로또 번호는 숫자여야 합니다.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public Integer readBonusNumber() {
        while (true) {
            try {
                System.out.println("보너스 번호를 입력해 주세요.");
                String bonusNumberInput = Console.readLine();

                return Integer.parseInt(bonusNumberInput);

            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 보너스 번호는 숫자여야 합니다.");
            }
        }
    }
}
