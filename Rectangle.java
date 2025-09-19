package DataHiding;

class Rectangle1{
    private double length;
    private double breadth;
    
    public double getLength()  //To Reading the property
    {
        return length;
    }
    public double getBreadth()
    {
        return breadth;
    }
    public void setLength(double l)  //To writing the property
    {
        if(l > 0)
            length = l;
        else
            length = 0;
    }
    public void setBreadth(double b)
    {
        if (b > 0)
            breadth = b;
        else
            breadth = 0;
    }
    
    public double area()
    {
        return length * breadth;
    }
    public double perimeter()
    {
        return 2*(length+breadth);
    }
    public boolean isSquare()
    {
        return length == breadth;
    }
}

public class Rectangle {

    public static void main(String[] args) {
        Rectangle1 rect = new Rectangle1();
        rect.setLength(10.10);
        rect.setBreadth(5.5);
        System.out.println(rect.getLength());
        System.out.println(rect.getBreadth());
        System.out.println("Area: "+rect.area());
        System.out.println("Perimeter: "+rect.perimeter());
        System.out.println("Is it a Square? "+rect.isSquare());
        
    }
    
}