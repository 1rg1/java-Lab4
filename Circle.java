public class Circle extends Shape {
    private double radius=1.0;
    //constructors
    public Circle(){}
    public Circle(double radius){
        setRadius(radius);
    }
    public Circle(String color,boolean filled,double radius){
        super(color,filled);
        setRadius(radius);
    }
    //setter
    public void setRadius(double radius){
        this.radius=radius;
    }
    //getter
    public double getRadius(){
        return radius;
    }
    //methods
    @Override
    public double calculateArea() {
        return radius*radius*Math.PI;
    }
    @Override
    public double calculateCircumference() {
        return radius*Math.PI*2;
    }
    public String toString(){
        return "A circle with radius = "+radius +", which is a subclass of "+super.toString();
    }
}
