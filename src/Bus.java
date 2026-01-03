public class Bus extends Vehicle implements Servicable {
    private int passengerCapacity;
    public Bus(String model,int year,double basePrice){
        setModel(model);
        setYear(year);
        setBasePrice(basePrice);
    }

    public Bus(String model,int year,double basePrice,int passengerCapacity){
        super(model,year,basePrice);
        this.passengerCapacity = passengerCapacity;
        setPassengerCapacity(passengerCapacity);
    }

    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    public void setPassengerCapacity(int passengerCapacity) {
        this.passengerCapacity = passengerCapacity;
    }
    @Override
    public double calculateInsuranceFee(){
        return basePrice / 100;
    }
    @Override
    public String toString(){
        return super.toString()+" " +passengerCapacity;
    }

    public void performService() {
        System.out.println("Need to change oil ");
    }
    public int getServiceIntervalKm(){
        return 60;
    }

}
