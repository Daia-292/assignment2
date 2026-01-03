
import java.util.ArrayList;
import java.util.Scanner;

public class FleetApp extends Vehicle{
    private ArrayList<Vehicle> vehicles = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void run() {
        System.out.println("Chose functions from menu.");
        boolean run = true;
        while (run) {
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    PrintAllVehicles();
                    break;
                case "2":
                    AddNewCar();
                    break;
                case "3":
                    AddNewBus();
                    break;
                case "4":
                    ShowTotalYearlyInsuranceFees();
                    break;
                case "5":
                    vehiclesOlderThan();
                    break;
                case "6":
                    PerformServiceForAllVehicles();
                    break;
                case "7":
                    run = false;
                    break;
            }
        }
    }

    private void PrintAllVehicles() {
        if (vehicles == null) {
            System.out.println("No vehicles in the fleet");
        } else {
            for (Vehicle v : vehicles) {
                System.out.println(v);
            }
        }
    }

    private void AddNewCar() {
        System.out.println("write model,year,base price and number of doors: ");
        String model2 = scanner.nextLine();
        int year2 = scanner.nextInt();
        int basePrice2 = scanner.nextInt();
        int numberOfDoors = scanner.nextInt();
        scanner.nextLine();
        Car car = new Car(model2, year2, basePrice2, numberOfDoors);
        vehicles.add(car);
        System.out.println("You added new car!");
    }

    private void AddNewBus() {
        System.out.println("write model,year,base price and passenger capacity: ");
        String model = scanner.nextLine();
        int year = scanner.nextInt();
        int basePrice = scanner.nextInt();
        int passengerCapacity = scanner.nextInt();
        Bus bus = new Bus(model, year, basePrice, passengerCapacity);
        scanner.nextLine();

        vehicles.add(bus);
        System.out.println("You added new bus!");
    }

    private void ShowTotalYearlyInsuranceFees() {
        int sum = 0;
        for (Vehicle v : vehicles) {
            sum += calculateInsuranceFee();
            System.out.println(sum);
        }

    }

    private void vehiclesOlderThan () {
        System.out.println("input the year: ");
        int current = scanner.nextInt();
        System.out.println("input n: ");
        int n = scanner.nextInt();
        scanner.nextLine();
        for (Vehicle v: vehicles){
            if (v.age(current) > n){
                System.out.println(v);
            }
        }
    }

    private void PerformServiceForAllVehicles(){
        for(Vehicle v : vehicles){
            if(v instanceof Servicable){
                Servicable s =  (Servicable) v;
                s.performService();
            }
        }

    }

    @Override
    public double calculateInsuranceFee() {
        return 0;
    }
}