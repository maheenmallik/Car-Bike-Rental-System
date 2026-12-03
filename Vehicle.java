public abstract class Vehicle {

    private final String id;
    private String brand;
    private String model;
    private double rentPerDay;
    private boolean available = true;

    protected Vehicle(String id, String brand, String model, double rentPerDay) {
        this.id = clean(id);
        this.brand = clean(brand);
        this.model = clean(model);
        this.rentPerDay = rentPerDay;
    }

  
    protected static String clean(String s) {
        return s == null ? "" : s.replace(",", " ").trim();
    }


    public String getId()            { return id; }
    public String getBrand()         { return brand; }
    public String getModel()         { return model; }
    public double getRentPerDay()    { return rentPerDay; }
    public boolean isAvailable()     { return available; }

    public void setBrand(String brand)          { this.brand = clean(brand); }
    public void setModel(String model)          { this.model = clean(model); }
    public void setRentPerDay(double rentPerDay) { this.rentPerDay = rentPerDay; }
    public void setAvailable(boolean available) { this.available = available; }


    public abstract double calculateRent(int days);


    public abstract String getType();


    public abstract String getDetails();

    protected abstract String getExtraData();

   
    public String toFileString() {
        return String.join(",", getType(), id, brand, model,
                String.valueOf(rentPerDay), String.valueOf(available), getExtraData());
    }

    @Override
    public String toString() {
        return id + " - " + brand + " " + model + " (" + getType() + ", Rs." + rentPerDay + "/day)";
    }
}
