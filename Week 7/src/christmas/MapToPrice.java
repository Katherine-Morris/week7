package christmas;
import java.util.HashMap;

public class MapToPrice {
    private HashMap<ChristmasGift, Integer> myMap;

    public MapToPrice() {
        myMap = new HashMap<ChristmasGift, Integer>();
    }

    public HashMap<ChristmasGift, Integer> getMap() {
        return myMap;
    }

    public void setMap(HashMap<ChristmasGift, Integer> map) {
        myMap = map;
    }

    public void addPair(ChristmasGift g) {
        myMap.put(g, (Integer)g.getPrice());
    }

    public void displayMap() {
        for (ChristmasGift gift : myMap.keySet()) {
            Integer price = myMap.get(gift);
            IO.println(gift.getName() + " -> " + price);
        }
    }

    public void displayWithPriceOver(int i) {
        for (HashMap.Entry<ChristmasGift, Integer> e : myMap.entrySet()) {
            if (e.getValue() >= i) {
                IO.println(e.getKey().getName());
            }
        }
    }
}