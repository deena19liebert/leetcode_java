import java.util.*;

class Solution {
    public int shoppingOffers(
        List<Integer> price,
        List<List<Integer>> special,
        List<Integer> needs
    ) {
        return minimumCost(price, special, needs, new HashMap<>());
    }

    private int minimumCost(
        List<Integer> price,
        List<List<Integer>> special,
        List<Integer> needs,
        Map<List<Integer>, Integer> memo
    ) {
        if (memo.containsKey(needs)) {
            return memo.get(needs);
        }

        int result = directCost(price, needs);

        for (List<Integer> offer : special) {
            List<Integer> remaining = new ArrayList<>();

            for (int i = 0; i < needs.size(); i++) {
                int left = needs.get(i) - offer.get(i);

                if (left < 0) {
                    remaining = null;
                    break;
                }

                remaining.add(left);
            }

            if (remaining != null) {
                result = Math.min(
                    result,
                    offer.get(offer.size() - 1)
                        + minimumCost(price, special, remaining, memo)
                );
            }
        }

        memo.put(needs, result);
        return result;
    }

    private int directCost(List<Integer> price, List<Integer> needs) {
        int cost = 0;

        for (int i = 0; i < needs.size(); i++) {
            cost += needs.get(i) * price.get(i);
        }

        return cost;
    }
}