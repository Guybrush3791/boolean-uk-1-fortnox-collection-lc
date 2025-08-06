package org.booleanuk;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        // GOOD OLD ARRAY

        int[] arr = new int[3];
        arr[0] = 12;
        arr[1] = 35;
        arr[2] = -1;

        int length = arr.length;
        System.out.println("arr lng: " + length);

        // arr[3] = -1; // --> this is not gonna works

        for (int x=0;x<arr.length;x++)
            System.out.println("value " + (x + 1) + ": " + arr[x]);

        // LIST - enhanced array

        List<Integer> list = new ArrayList<>(3);
        list.add(12); // add element
        list.add(35);
        list.add(-1);

        list.add(-1);
        System.out.println(list);

        int val1 = list.get(0); // --> arr[0]
        System.out.println("val 1: " + val1);

        int size = list.size(); // --> size --> arr length
        System.out.println("list size: " + size);

        boolean isEmpty = list.isEmpty(); // is empty method
        System.out.println("list empty? " + isEmpty);

        list.addAll(List.of(1, 2, 3)); // add multiple elem

        boolean listContsMin1 = list.contains(-1);
        System.out.println("list contains -1? " + listContsMin1);

        boolean listConts99 = list.contains(99);
        System.out.println("list contains 99? " + listConts99);

        // list.clear(); // make list empty

        list.set(2, 99);
        System.out.println(list);


        // Set - like list without order or repetition

        Set<Integer> set = new HashSet<>();
        set.add(12);
        set.add(35);
        set.add(-1);
        // set.add(-1); // useless
        // set.add(-1); // useless

        System.out.println(set);

        boolean setContsMin1 = set.contains(-1);
        boolean setConts99 = set.contains(99);

        System.out.println("set contains -1? " + setContsMin1);
        System.out.println("set contains 99? " + setConts99);

        set.remove(-1);

        System.out.println(set);

        // Map

        Map<String, Integer> map = new HashMap<>();

        map.put("h", 1);
        map.put("e", 1);
        map.put("l", 2);
        map.put("o", 1);

        System.out.println(map);

        String myStr = "hello, world!";
        Map<Character, Integer> occMap = new HashMap<>();

        for (char c : myStr.toCharArray()) {

            if (!occMap.containsKey(c)) {
                occMap.put(c, 1);
            } else {

                int oldOcc = occMap.get(c); // old occurrence
                occMap.put(c, oldOcc + 1);
            }
        }

        System.out.println(occMap);
    }
}