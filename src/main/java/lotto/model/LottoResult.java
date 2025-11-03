package lotto.model;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoResult {

    private final Map<LottoRank, Integer> rankCounts;
    private final long totalPrize;
    private final double profitRate;

    public LottoResult(List<LottoRank> ranks, Amount amount) {
        this.rankCounts = calculateRankCounts(ranks);

        this.totalPrize = calculateTotalPrize(rankCounts);

        this.profitRate = calculateProfitRate(amount.getAmount());
    }

    private Map<LottoRank, Integer> calculateRankCounts(List<LottoRank> ranks) {
        Map<LottoRank, Integer> counts = new EnumMap<>(LottoRank.class);
        for (LottoRank rank : LottoRank.values()) {
            if (rank != LottoRank.LOSE) {
                counts.put(rank, 0);
            }
        }

        for (LottoRank rank : ranks) {
            counts.computeIfPresent(rank, (key, count) -> count + 1);
        }
        return counts;
    }

    private long calculateTotalPrize(Map<LottoRank, Integer> rankCounts) {
        return rankCounts.entrySet().stream()
                .mapToLong(entry -> entry.getKey().getPrizeMoney() * entry.getValue())
                .sum();
    }

    private double calculateProfitRate(int purchaseAmount) {
        return (double) totalPrize / purchaseAmount;
    }

    public Map<LottoRank, Integer> getRankCounts() {
        return rankCounts;
    }

    public long getTotalPrize() {
        return totalPrize;
    }

    public double getProfitRate() {
        return profitRate;
    }
}