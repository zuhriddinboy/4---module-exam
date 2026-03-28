package task1;

public class Main1 {

    static void main(String[] args) {

        // Bu task race condition muamosiga duch kelgan
        /*RaceCondition raceCondition = new RaceCondition();
        for (int i = 0; i < 1000; i++) {
            new Thread(raceCondition).start();
        }

        System.out.println(raceCondition.getN());*/


        // Bu esa race condition muammosida xalos bo'lgan holati
        RaceConditionFix raceConditionFix = new RaceConditionFix();

        for (int i = 0; i < 1000; i++) {
            new Thread( raceConditionFix ).start();
        }

        System.out.println( raceConditionFix.getN() );
    }
}
