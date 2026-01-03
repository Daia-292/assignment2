public class Main {
    public static void main(String[] args) {
        FleetApp b = new FleetApp();
        b.run();
        Servicable s = new Car("BMW",2024,7000000,4);
        s.performService();

        System.out.println(s);
    }
}
