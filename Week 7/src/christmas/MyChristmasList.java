package christmas;
import java.util.ArrayList;

public class MyChristmasList {
    private ArrayList<ChristmasGift> myList;

    public MyChristmasList() {
        myList = new ArrayList<>();
    }

    public ArrayList<ChristmasGift> getList() {
        return myList;
    }

    public void setList(ArrayList<ChristmasGift> list) {
        this.myList = list;
    }

    public void addGift(ChristmasGift gift) {
        myList.add(gift);
    }

    public ChristmasGift getGift(int index) {
        return myList.get(index);
    }

    public void setGift(int index, ChristmasGift gift) {
        myList.set(index, gift);
    }

    public int getSize() {
        return myList.size();
    }

    public void displayList() {
        for (ChristmasGift gift : myList) {
            gift.displayGift();
        }
    }

    
}
