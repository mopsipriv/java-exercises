package viikko2.task04;

public class Circle extends Shape {
    private double radius;
    
    public Circle(double radius){
        this.radius = radius;
    }

    @Override
    public String toString(){
        return "Circle{radius=" + radius + ", area=" + area() + "}";
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof Circle)) return false;
        Circle other = (Circle)o;
        return this.radius == other.radius;
    }

    @Override
    public double area(){
        double circleArea = Math.PI * radius * radius;
        return circleArea;
    }
}