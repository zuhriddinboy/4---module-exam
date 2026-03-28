package task7;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class Main7 {
    static void main(String[] args) throws InterruptedException {

        List<Integer> list = new ArrayList<>();
        List<Integer> integerList = Collections.synchronizedList(list);

        for (int i = 0; i < 10; i++) {
            new Thread( () -> {
                for (int j = 0; j < 1000; j++) {
                    integerList.add( j );
                }
            } ).start();
        }


        Thread.sleep( 5000 );
        System.out.println( integerList.size() );


        ConcurrentHashMap.KeySetView<Object, Boolean> set = ConcurrentHashMap.newKeySet();

        new Thread( () -> {
            for (int i = 0; i < 1000; i++) {
                set.add( i );
            }
        } ).start();

        new Thread( () -> {
            for (int i = 1000; i < 2000; i++) {
                set.add( i );
            }
        } ).start();

        new Thread( () -> {
            for (int i = 2000; i < 3000; i++) {
                set.add( i );
            }
        } ).start();

        System.out.println(set.size());
    }
}
