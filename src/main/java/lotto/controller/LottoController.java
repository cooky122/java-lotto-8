package lotto.controller;

import java.util.List;
import lotto.model.Amount;
import lotto.model.Lotto;
import lotto.model.LottoRank;
import lotto.model.LottoMachine;
import lotto.model.LottoResult;
import lotto.view.Input;
import lotto.view.Output;

public class LottoController {
    private final Input input = new Input();
    private final Output output = new Output();

    public void run() {

        Amount purchaseAmount = input.readPurchaseAmount();

        int numberOfLottos = purchaseAmount.getTicketCount();

        LottoMachine lottoMachine = new LottoMachine();
        List<Lotto> lottos = lottoMachine.generateLotto(numberOfLottos);
        output.printGeneratedLotto(lottos);

        Lotto winningLotto = input.readWinningNumber();
        int bonusNumber = input.readBonusNumber();

        List<LottoRank> ranks = lottoMachine.determineRank(lottos, winningLotto, bonusNumber);
        LottoResult lottoResult = new LottoResult(ranks, purchaseAmount);
        output.printLottoResult(lottoResult);
    }
}
