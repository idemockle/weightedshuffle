package com.github.idemockle.shuffle;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;


public class WeightedShuffleQueueTest {

    @Test
    public void test() {
        Map<String, Double> itemToWeight = new LinkedHashMap<>();
        itemToWeight.put("likely01", 5.);
        itemToWeight.put("likely02", 5.);
        itemToWeight.put("likely03", 5.);
        itemToWeight.put("likely04", 5.);
        itemToWeight.put("mid01", 2.);
        itemToWeight.put("mid02", 2.);
        itemToWeight.put("mid03", 2.);
        itemToWeight.put("mid04", 2.);
        itemToWeight.put("unlikely01", .1);
        itemToWeight.put("unlikely02", .1);
        itemToWeight.put("unlikely03", .1);
        itemToWeight.put("unlikely04", .1);
        itemToWeight.put("unlikely05", .1);
        itemToWeight.put("unlikely06", .1);
        itemToWeight.put("unlikely07", .1);

        WeightedShuffleQueue<String> queue = new WeightedShuffleQueue<>(
            List.copyOf(itemToWeight.keySet()),
            List.copyOf(itemToWeight.values()));

        while (queue.hasNext()) {
            System.out.println(queue.pop());
        }

    }


}
