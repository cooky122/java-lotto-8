package lotto.view;

import java.util.List;
import java.util.Map;
import lotto.model.Lotto;
import lotto.model.LottoRank;
import lotto.model.LottoResult;

public class Output {
    public void printGeneratedLotto(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");

        for(Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printLottoResult(LottoResult result) {
        System.out.println("당첨 통계\n---");

        Map<LottoRank, Integer> rankCounts = result.getRankCounts();

        System.out.printf("3개 일치 (%,d원) - %d개\n",
                LottoRank.FIFTH.getPrizeMoney(),
                rankCounts.getOrDefault(LottoRank.FIFTH, 0));

        System.out.printf("4개 일치 (%,d원) - %d개\n",
                LottoRank.FOURTH.getPrizeMoney(),
                rankCounts.getOrDefault(LottoRank.FOURTH, 0));

        System.out.printf("5개 일치 (%,d원) - %d개\n",
                LottoRank.THIRD.getPrizeMoney(),
                rankCounts.getOrDefault(LottoRank.THIRD, 0));

        System.out.printf("5개 일치, 보너스 볼 일치 (%,d원) - %d개\n",
                LottoRank.SECOND.getPrizeMoney(),
                rankCounts.getOrDefault(LottoRank.SECOND, 0));

        System.out.printf("6개 일치 (%,d원) - %d개\n",
                LottoRank.FIRST.getPrizeMoney(),
                rankCounts.getOrDefault(LottoRank.FIRST, 0));

        System.out.printf("총 수익률은 %.1f%%입니다.\n", result.getProfitRate() * 100);
    }
}
