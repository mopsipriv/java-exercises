package viikko2.task05;

public class HourlyEmployee extends Employee{
    private double hourlyRate;
    private double hoursPerMonth;

    public HourlyEmployee(String name, double hourlyRate, double hoursPerMonth){
        super(name);
        this.hourlyRate = hourlyRate;
        this.hoursPerMonth = hoursPerMonth;
    }

    @Override
    public double monthlyPay(){
        double pay = hourlyRate * hoursPerMonth;
        return pay;
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof HourlyEmployee)) return false;
        HourlyEmployee other = (HourlyEmployee)o;
        return this.hourlyRate == other.hourlyRate && this.hoursPerMonth == other.hoursPerMonth && java.util.Objects.equals(this.name, other.name);
    }

    @Override
    public String toString(){
        return "HourlyEmployee{name='" + name + "', hourlyRate=" + hourlyRate + ", hoursPerMonth=" + hoursPerMonth + ", monthlyPay=" + monthlyPay() + "}";
    }
}
