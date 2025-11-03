package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class LottoGame {
    private List<List<Integer>> generateLotto(int numberOfLottos) {
        List<List<Integer>> lottos = new ArrayList<>();

        for(int i=0; i<numberOfLottos; i++) {
            List<Integer> lotto = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            lotto.sort(Comparator.naturalOrder());
            lottos.add(lotto);
        }

        return lottos;
    }

    private List<Integer> determineRank(List<Lotto> purchasedLottos, Lotto winningLotto, int bonusNumber) {
        List<Integer> ranks = new ArrayList<>();
        boolean bonus = false;

        for (Lotto lotto : purchasedLottos) {
            int matchCount = lotto.countMatches(winningLotto);

            if (matchCount == 5) {
                bonus = lotto.contains(bonusNumber);
            }

            int rank = calculateRank(matchCount, bonus);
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
