public abstract class Shape {
    private String color;
    private boolean filled;
    public Shape() {
        // setColor("green");
        // setFilled(true);
    }
    public Shape(String color, boolean filled) {
        setColor(color);
        setFilled(filled);
    }
    //setter
    public void setColor(String color) {
        this.color = color;
    }
    public void setFilled(boolean filled) {
        this.filled = filled;
    }
    //getter
    public String getColor() {
        return this.color;
    }
    public boolean isFilled() {
        return filled;
    }

    public abstract double calculateArea();
    public abstract double calculateCircumference();

    public String toString() {
        if (isFilled())
           return "A shape with color of "+color+" and filled";

        return "A shape with color of "+color+" and not filled";}
}
