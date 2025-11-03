package lotto.model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class LottoMachine {

    public List<Lotto> generateLotto(int numberOfLottos) {
        List<Lotto> lottos = new ArrayList<>();

        for(int i=0; i<numberOfLottos; i++) {
            List<Integer> lottoNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            lottos.add(new Lotto(lottoNumbers));
        }

        return lottos;
    }

    public List<LottoRank> determineRank(List<Lotto> purchasedLottos, Lotto winningLotto, int bonusNumber) {
        List<LottoRank> ranks = new ArrayList<>();

        for (Lotto lotto : purchasedLottos) {
            int matchCount = lotto.countMatches(winningLotto);

            boolean hasBonus = lotto.contains(bonusNumber);

            LottoRank rank = LottoRank.valueOf(matchCount, hasBonus);

            ranks.add(rank);
        }

        return ranks;
    }

    private int calculateRank(int matchCount, boolean bonus) {
        if (matchCount == 6)
            return 1;
        if (matchCount == 5 && bonus)
            return 2;
        if (matchCount == 5)
            return 3;
        if (matchCount == 4)
            return 4;
        if (matchCount == 3)
            return 5;
        return 0;
    }
}
