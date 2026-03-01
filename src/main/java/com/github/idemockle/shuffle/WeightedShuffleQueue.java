package com.github.idemockle.shuffle;

import java.util.List;
import java.util.Random;
import java.util.TreeMap;

public class WeightedShuffleQueue<T> {

    private TreeMap<RangeKey, PoppableElement<T>> weightToElement;
    private double usedTreeWeight = 0;
    private double totalTreeWeight;
    private int totalUsedElements = 0;
    private final int totalElements;
    private final Random random = new Random();

    public WeightedShuffleQueue(List<T> elements, List<Double> weights) {
        if (elements.size() != weights.size()) {
            throw new RuntimeException("There must be the same number of elements and weights");
        }

        double endWeight = 0;
        double startingWeight = 0;
        weightToElement = new TreeMap<>();
        for (int i = 0; i < elements.size(); i++) {
            endWeight = startingWeight + weights.get(i);
            var key = RangeKey.of(startingWeight, endWeight);
            weightToElement.put(key, new PoppableElement<>(key, elements.get(i)));
            startingWeight = endWeight;
        }
        this.totalTreeWeight = endWeight;

        this.totalElements = elements.size();
    }

    public T pop() {
        if (!hasNext()) {
            return null;
        }

        if (usedTreeWeight > totalTreeWeight / 2.) {
            rebalanceTree();
        }

        while (true) {
            double randomVal = random.nextDouble(totalTreeWeight);
            PoppableElement<T> picked = weightToElement.get(RangeKey.query(randomVal));
            if (picked == null) {
                throw new RuntimeException("Key was not in map; should never happen");
            }
            if (!picked.isAvailable()) {
                continue;
            }

            picked.setAvailable(false);
            usedTreeWeight += picked.getKey().getEnd() - picked.getKey().getStart();
            totalUsedElements++;
            
            return picked.getElement();
        }
    }

    public boolean hasNext() {
        return totalUsedElements != totalElements;
    }

    private void rebalanceTree() {
        double startingWeight = 0;

        TreeMap<RangeKey, PoppableElement<T>> newTree = new TreeMap<>();
        for (var entry : weightToElement.entrySet()) {
            if (entry.getValue().isAvailable()) {
                var elementWeight = entry.getKey().getEnd() - entry.getKey().getStart();
                var nextStart = startingWeight + elementWeight;
                var newKey = RangeKey.of(startingWeight, nextStart);
                newTree.put(newKey, new PoppableElement<>(RangeKey.of(startingWeight, nextStart), entry.getValue().getElement()));
                startingWeight = nextStart;
            }
        }

        weightToElement = newTree;
        usedTreeWeight = 0;
        totalTreeWeight = weightToElement.lastKey().getEnd();
    }

}
