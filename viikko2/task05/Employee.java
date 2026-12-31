package viikko2.task05;

public class Employee {
    protected String name;

    public Employee(String name){
        this.name = name;
    }

    public double monthlyPay(){
        return 0;
    }

    @Override
    public String toString(){
        return "Employee{name='" + name + "'}";
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee other = (Employee) o;
        return java.util.Objects.equals(this.name, other.name);
    }

    public static void main(String[] args) throws Exception{
        Employee[] payroll = {
            new HourlyEmployee("Mops", 4, 100),
            new SalariedEmployee("Vidra", 1500)
        };
        double sum = 0;
        for (Employee e : payroll){
            System.out.println(e);
            sum += e.monthlyPay();
        }
        System.out.println(sum);
    }

}
