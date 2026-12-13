public class Triangle extends Shape {
    private double base;
    private double height;
    // private double s1;
    // private double s2;

    public Triangle (){}
    public Triangle (double base, double height, double s1,
                     double s2){
        setBase(base);
        setHeight(height);
        // setS1(s1);
        // setS2(s2);
    }
    public Triangle (double base, double height, double s1,
                     double s2,String color ,boolean filled){
        super(color,filled);
        setBase(base);
        setHeight(height);
        // setS1(s1);
        // setS2(s2);
    }
    //setter
    public void setBase(double base){
        this.base=base;
    }
    public void setHeight(double height){
        this.height=height;
    }
    // public void setS1(double s1) {
    //     this.s1 = s1;
    // }
    // public void setS2(double s2) {
    //     this.s2 = s2;
    // }
    //getter
    public double getBase(){
        return base;
    }
    public double getHeight() {
        return height;
    }
    // public double getS1() {
    //     return s1;
    // }
    // public double getS2() {
    //     return s2;
    // }

    //method
    @Override
    public double calculateArea() {
        return (base*height)/2;
    }
    @Override
    public double calculateCircumference() {
        return 3*base;
    }
    public String toString(){
        return "A Triangle with base = "+base+" and height = "
                +height+ ". second side = "+s1+" third side = "+s2+
                ", which is a subclass of "+super.toString();
        }
}
