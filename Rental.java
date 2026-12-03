import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Rental implements Payable {

   
    public static final double LATE_FINE_RATE = 0.5;

    private final String rentalId;
    private final Vehicle vehicle;
    private final Customer customer;
    private final LocalDate startDate;
    private final int days;
    private LocalDate returnDate;      
    private double amountPaid;

    public Rental(String rentalId, Vehicle vehicle, Customer customer, LocalDate startDate, int days) {
        this.rentalId = rentalId;
        this.vehicle = vehicle;
        this.customer = customer;
        this.startDate = startDate;
        this.days = days;
    }

 
    public String getRentalId()     { return rentalId; }
    public Vehicle getVehicle()     { return vehicle; }
    public Customer getCustomer()   { return customer; }
    public LocalDate getStartDate() { return startDate; }
    public int getDays()            { return days; }
    public LocalDate getReturnDate(){ return returnDate; }
    public double getAmountPaid()   { return amountPaid; }
    public LocalDate getDueDate()   { return startDate.plusDays(days); }
    public boolean isActive()       { return returnDate == null; }

  
    public boolean isOverdue(LocalDate today) {
        return isActive() && today.isAfter(getDueDate());
    }

    public long getLateDays(LocalDate endDate) {
        return Math.max(0, ChronoUnit.DAYS.between(getDueDate(), endDate));
    }

    public double getBaseRent() {
        return vehicle.calculateRent(days);   
    }

    public double getLateFine(LocalDate endDate) {
        return getLateDays(endDate) * vehicle.getRentPerDay() * LATE_FINE_RATE;
    }

    public double getBill(LocalDate endDate) {
        return getBaseRent() + getLateFine(endDate);
    }

    
    public void markReturned(LocalDate date) {
        this.returnDate = date;
        this.amountPaid = getBill(date);
    }

    
    public void restoreReturn(LocalDate date, double amountPaid) {
        this.returnDate = date;
        this.amountPaid = amountPaid;
    }

    
    @Override
    public double getAmountToPay() {
        return isActive() ? getBill(LocalDate.now()) : amountPaid;
    }

    @Override
    public String getPayerId() {
        return customer.getLicenseNo();
    }

    
    public String toFileString() {
        return String.join(",", rentalId, vehicle.getId(), customer.getName(), customer.getPhone(),
                customer.getLicenseNo(), startDate.toString(), String.valueOf(days),
                returnDate == null ? "-" : returnDate.toString(), String.valueOf(amountPaid));
    }
}
