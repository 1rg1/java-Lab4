//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() { Scanner sc = new Scanner(System.in);
      ArrayList<Shape> shapes= new ArrayList<>();
      System.out.println("\n----------- Welcome to Shape Calculator ----------");
    int choice =1;
    do{
          System.out.println("\n1. Circle"+"\n2. Rectangle"+"\n3. Triangle"+"\n4. Exit"+"\n\nChoose a shape:");
          choice = sc.nextInt();
          if(choice<1 || choice>4){
              System.out.println("Invalid choice");
              continue;
          }
          if(choice==1){
              System.out.println("Enter the radius:");
              int radius = sc.nextInt();
              Circle c1 = new Circle(radius);
              System.out.println(c1);
              System.out.println("Area of the circle = "+c1.calculateArea());
              System.out.println("circumference of the circle = "+c1.calculateCircumference());

          }
          else if(choice==2){
              System.out.println("Enter the height:");
              int height = sc.nextInt();
              System.out.println("Enter the width:");
              int width = sc.nextInt();

              Rectangle r1 = new Rectangle();
              System.out.println(r1);
              System.out.println("Area of the Rectangle = "+r1.calculateArea());
              System.out.println("Perimeter of the Rectangle = "+r1.calculateCircumference());

          }
          else if (choice==3){
              System.out.println("Enter the height:");
              int height = sc.nextInt();
              System.out.println("Enter the base:");
              int base = sc.nextInt();
              System.out.println("Enter the remain sides of triangle:");
              int s1 = sc.nextInt();
              int s2 = sc.nextInt();
              Triangle t1 = new Triangle(base,height,s1,s2);
              System.out.println(t1);
              System.out.println("Area of the Rectangle = "+t1.calculateArea());
              System.out.println("Perimeter of the Rectangle = "+t1.calculateCircumference());

          }


      }while (choice!=4);

//    System.out.println("\n"+"----------- Test Circle ----------");
//      Circle c1 = new Circle();
//      Circle c2 = new Circle("red",true,5);
//      c2.setRadius(10);
//      System.out.println(c1);
//      System.out.println(c2);
//
//      System.out.println("Getter:\nradius of first circle = "+c1.getRadius());
//      System.out.println("radius of second circle = "+c2.getRadius());
//      System.out.println("Area of the first circle = "+c1.calculateArea());
//      System.out.println("Circumference of the first circle = "+c1.calculateCircumference());
//
//      System.out.println("\n"+"----------- Test Rectangle ----------");
//      Rectangle r1 = new Rectangle();
//         r1.setWidth(5);
//         r1.setHeight(10);
//      System.out.println("Getter:\n"+r1.getWidth());
//      System.out.println(r1.getHeight());
//      System.out.println(r1);
//      System.out.println("Area of the rectangle = "+r1.calculateArea());
//      System.out.println("Perimeter of the rectangle = "+r1.calculateCircumference());
//
//    System.out.println("\n"+"----------- Test Triangle ----------");
//    Triangle triangle = new Triangle ();
//    Triangle triangle2 = new Triangle (10,9,5,8);
//    triangle.setS1(10);
//    triangle.setS2(5);
//    triangle.setBase(6);
//    triangle.setHeight(7);
//
//
//    System.out.println("Getter:\n"+triangle.getS1());
//    System.out.println(triangle.getS2());
//    System.out.println(triangle.getBase());
//    System.out.println(triangle.getHeight());
//    System.out.println(triangle);
//    System.out.println("Area of first triangle = "+triangle.calculateArea());
//    System.out.println("Circumference of first triangle = "+triangle.calculateCircumference());
//    System.out.println("Area of second triangle = "+triangle2.calculateArea());
//    System.out.println("Circumference of second triangle = "+triangle2.calculateCircumference());
}