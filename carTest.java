package byannalfr;

public class carTest {
    public static void main(String[] args) {
        car car1 = new car();
        car1.infoCar();
        System.out.println();

        car car2 = new car(2, false);
        car2.infoCar();
    }
}
