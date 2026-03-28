package task4;

import java.time.LocalTime;
import java.util.Date;
import java.util.Scanner;
import java.util.Stack;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

public class Main4 {

    static String correctphone = "941112233";
    static String correctpassword = "Cat";

    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        LocalTime time = LocalTime.now().plusHours(1);

        AtomicInteger count = new AtomicInteger();

        while ( true ){
            count.incrementAndGet();
            if ( count.get() == 4 ){
                if ( time.isBefore( LocalTime.now() )){
                    System.out.println("you are blocked an hour");
                }
            }

            System.out.print("Enter your phone: ");
            String phone = scanner.nextLine();
            System.out.print("Enter your password: ");
            String password = scanner.nextLine();

            boolean login = login(phone, password);

            if ( !login ) {
                System.out.println( "try again.." );
            } else {
                System.out.println("succesfully");
                return;
            }

        }


    }

    public static boolean login( String phone, String password ){
        if ( !correctphone.equals( phone)  ){
            return false;
        }
        if ( !correctpassword.equals( password ) ){
            return false;
        }

        return true;
    }


}
