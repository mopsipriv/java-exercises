package viikko2.task04;

public class Rectangle extends Shape {
    private int width;
    private int height;
    
    public Rectangle(int width, int height){
        this.width = width;
        this.height = height;
    }

    @Override
    public String toString(){
        return "Rectangle{width=" + width + ", height=" + height + ", area=" + area() + "}";
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof Rectangle)) return false;
        Rectangle other = (Rectangle)o;
        return this.width == other.width && this.height == other.height;
    }

    @Override
    public double area(){
        double rectangleArea = width * height;
        return rectangleArea;
    }
}
