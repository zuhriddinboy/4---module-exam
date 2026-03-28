package task2;

import java.lang.annotation.Target;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class Restaurant {

    private boolean buffer;
    private String cook;

    ReentrantLock lock = new ReentrantLock();
    Condition condition = lock.newCondition();

    public void setProducer( String food ){

        try {
            if ( buffer == true ){
                condition.await();
            }
            buffer = true;
            cook = food;

            System.out.println(Thread.currentThread().getName() + "--> " + cook + " tayyor..");
            Thread.sleep( 200 );
            condition.signal();
        }catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    public void getConsumer(){

        try {
            if ( buffer == false ){
                condition.await();
            }
            buffer = false;
            System.out.println(Thread.currentThread().getName() + "--> " + cook + " olindi.");
            cook = null;
            Thread.sleep( 200 );
            condition.await();
        }catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


    }


}
