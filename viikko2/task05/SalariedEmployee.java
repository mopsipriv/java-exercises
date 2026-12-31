package viikko2.task05;

public class SalariedEmployee extends Employee{
    private double monthlySalary;

    public SalariedEmployee(String name, double monthlySalary){
        super(name);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double monthlyPay(){
        double pay = monthlySalary;
        return pay;
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof SalariedEmployee)) return false;
        SalariedEmployee other = (SalariedEmployee)o;
        return this.monthlySalary == other.monthlySalary && java.util.Objects.equals(this.name, other.name);
    }

    @Override
    public String toString(){
        return "SalariedEmployee{name='" + name + "', monthlySalary=" + monthlySalary + ", monthlyPay=" + monthlyPay() + "}";
    }
}
