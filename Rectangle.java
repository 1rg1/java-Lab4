public class Rectangle extends Shape{
    private double width=1.0;
    private double height=1.0;

    public Rectangle(){}
    public Rectangle(double width, double height){
        setWidth(width);
        setHeight(height);
    }
    public Rectangle(String color,boolean filled,double width, double height){
        super(color,filled);
        setWidth(width);
        setHeight(height);
    }
    //setter
    public void setWidth(double width){
        this.width=width;
    }
    public void setHeight(double height){
        this.height=height;
    }
    //getter
    public double getWidth(){
        return width;
    }
    public double getHeight(){
        return height;
    }
    //method
    @Override
    public double calculateArea() {
        return width*height;
    }
    @Override
    public double calculateCircumference() {
        return (width+height)*2;
    }
    public String toString(){
        return "A rectangle with width = "+width +" and height = "
                +height+", which is a subclass of "+super.toString();
        }

}
