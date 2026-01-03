import java.time.LocalDate;

public abstract class Vehicle {
    private int id;
    private static int idGen = 1;
    private String model;
    protected int year;
    protected double basePrice;

    public Vehicle() {
        this.id = idGen++;
    }

    public Vehicle(String model, int year, double basePrice) {
        this();
        setModel(model);
        setYear(year);
        setBasePrice(basePrice);
    }

    public double getBasePrice() {
        return basePrice;
    }

    public int getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice > 0) {
            this.basePrice = basePrice;
        }
    }

    public void setYear(int year) {
        if (year > 1885 && year <= 2026) {
            this.year = year;
        } else System.out.println("year must be in a reasonable range");
    }

    public void setModel(String model) {
        if (model == null) {
            System.out.println("Model must not be null or empty");
        }
        this.model = model;
    }

    public int age(int currentYear) {
        currentYear = LocalDate.now().getYear();
        return currentYear - year;
    }

    public abstract double calculateInsuranceFee();

    @Override
    public String toString() {
        return id + " " + model + " " + year + " " + basePrice;
    }
}
