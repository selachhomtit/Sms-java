package co.istad.collectionframework;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {
    public static void main(String[] args) {
        List<String> players = new ArrayList<>();
        List<Double> rating = new ArrayList<>();

        players.add("Messi");
        players.add("Neymar");

        rating.add(9.9);
        rating.add(9.0);

        for (int i = 0; i < players.size(); i++){
            System.out.println(players.get(i) + " Has rating : " + rating.get(i));
        }
        // List<Integer> oldnumbers = List.of(8888,9999);
        // List<Integer> numbers = new ArrayList<>();
        // numbers.add(100);
        // numbers.add(200);
        // numbers.add(300);

        // numbers.set(0,1000);
        //numbers.add(3,19);
        // numbers.addFirst(60);
        // numbers.addLast(1009);
        // numbers.remove(Integer.valueOf(300));
        // numbers.addAll(oldnumbers);
        // numbers.remove(0);
        // for(int i = 0; i < numbers.size(); i++) {
        //    System.out.println("normal for: "+numbers.get(i));
        //}

        // for (Integer num : numbers){
        //    System.out.println("enhance for: "+ num);
        //}
    }
}
