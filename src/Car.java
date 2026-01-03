public class Car extends Vehicle implements Servicable{
    private int numberOfDoors;
    public Car(String model,int year,double basePrice,int numberOfDoors){
        super(model,year,basePrice);
        this.numberOfDoors = numberOfDoors;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }
    public void setNumberOfDoors(int numberOfDoors) {
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public double calculateInsuranceFee(){
        return basePrice * 0.15;
    }
    @Override
    public String toString(){
        return super.toString()+" "+numberOfDoors;
    }

    public void performService() {
        System.out.println("You need to change headlights");
    }

    public int getServiceIntervalKm(){
        return 80;
    }
}
