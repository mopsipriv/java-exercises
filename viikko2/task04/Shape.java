package viikko2.task04;

public class Shape {
    public double area(){
        return 0;
    }

    @Override
    public String toString(){
        return "Shape{}";
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        return o != null && getClass() == o.getClass();
    }

    public static void main(String[] args) throws Exception{
        Shape[] shapes = {
            new Rectangle(4,5),
            new Circle(4)
        };
        double totalArea = 0;
        for (Shape s : shapes){
            System.out.println(s);
            totalArea += s.area();
        }
        System.out.println(totalArea);
    }
}
