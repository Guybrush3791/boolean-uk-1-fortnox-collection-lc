package org.booleanuk;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ShopListManager {

    /*
     * Create a program that asks the user how many items they want to add to a shopping list
     * and then prompts them to enter each item's name and price. It should use two
     * ArrayLists - one for item names (as strings) and one for their prices (as integer).
     *
     * After all items are added, the program will iterate over the lists to calculate the
     * total cost and identify the most expensive item.
     *
     * Finally, display a message that varies based on the total cost:
     * - if it's over $100, suggest looking for discounts
     * - if between $50 and $100, note it's a moderate spend
     * - otherwise, say it's budget-friendly
     */

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<String> itemNames = new ArrayList<>();
        List<Integer> itemPrices = new ArrayList<>();

        System.out.println("How many items do you wanna buy?");
        String strItemCount = sc.nextLine();
        int itemCount = Integer.valueOf(strItemCount);

        for (int x=0;x<itemCount;x++) {

            System.out.print("Item name: ");
            String itemName = sc.nextLine();

            System.out.print("Item price: ");
            String strItemPrice = sc.nextLine();
            int itemPrice = Integer.valueOf(strItemPrice);

            itemNames.add(itemName);
            itemPrices.add(itemPrice);
        }

        System.out.println("Item names:\n" + itemNames);
        System.out.println("Item prices:\n" + itemPrices);

        int maxIndexPrice = 0;
        int maxPrice = Integer.MIN_VALUE;
        for (int x=0;x<itemPrices.size();x++) {

            int price = itemPrices.get(x);

            if (maxPrice < price) {

                maxIndexPrice = x;
                maxPrice = price;
            }
        }

        String maxNamePrice = itemNames.get(maxIndexPrice);

        System.out.println("Max price item: " + maxNamePrice + " " + maxPrice + "$");

        if (maxPrice < 50) System.out.println("Budget friendly");
        else if (maxPrice < 100) System.out.println("Moderate spend");
        else System.out.println("Looking for discount");
    }
}
