import java.util.ArrayList;

import christmas.*;

import christmas.MyChristmasList;

public class Test {
    public static void main(String[] args) throws Exception {
        MyChristmasList christmasList = new MyChristmasList();
        christmasList.addGift(new ChristmasGift("Smartphone", "Alice", 800));
        christmasList.addGift(new ChristmasGift("Laptop", "Bob", 1200));    
        christmasList.addGift(new ChristmasGift("Headphones", "Charlie", 200));
        christmasList.addGift(new ChristmasGift("Smartwatch", "Diana", 400));
        christmasList.addGift(new ChristmasGift("Tablet", "Eve", 1200));
        MapToPrice map = new MapToPrice();
        for (ChristmasGift gift : christmasList.getList()) {
            map.addPair(gift);
        }
        map.displayWithPriceOver(500);

    }

    public static Boolean hasPrice(MapToPrice m, int i) {
        return m.getMap().containsValue(i);
    }

    public static void displayRecipients(MyChristmasList list) {
        int index = 1;
        for (ChristmasGift gift : list.getList()) {
            IO.println("Recipient " + index + ": " + gift.getRecipient());
            index++;
        }
    }

    public static ArrayList<ChristmasGift> getMostExpensiveGifts(MyChristmasList list) {
        ArrayList<ChristmasGift> mostExpensiveGifts = new ArrayList<>();

        if (list.getSize() > 0) {
            int highestPrice = list.getGift(0).getPrice();
            mostExpensiveGifts.add(list.getGift(0));

            for (ChristmasGift gift : list.getList().subList(1, list.getSize())) {
                int price = gift.getPrice();
                if (price > highestPrice) {
                    highestPrice = price;
                    mostExpensiveGifts.clear();
                    mostExpensiveGifts.add(gift);
                }
                else if (price == highestPrice) {
                    mostExpensiveGifts.add(gift);
                }   
            } 
        }
        return mostExpensiveGifts;
    }
}
