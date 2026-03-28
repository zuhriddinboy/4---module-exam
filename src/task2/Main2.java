package task2;

public class Main2 {
    static void main(String[] args) {

        Restaurant restaurant = new Restaurant();

        String[] foods = { "Manti", "Osh", "Sho`rva", "Mastava" };

        new Thread( () -> {
            for (String food : foods) {
                restaurant.setProducer( food );
            }
        }).start();

        new Thread( () -> {
            for (int i = 0; i < 4; i++) {
                restaurant.getConsumer();
            }
        } ).start();


    }
}
