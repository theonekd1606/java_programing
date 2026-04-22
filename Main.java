//abstract class shape
abstract class Shape {
double dim1;
double dim2;

Shape(double dim1,double dim2) {
this.dim1 = dim1;
this.dim2 = dim2;
}

abstract double area();
}

class rectangle extends Shape {
rectangle(double length, double width) {
super(length, width);
}
double area() {
return dim1 * dim2;
}
}

class triangle extends Shape {
triangle(double base, double height) {
super(base, height);
}

double area() {
return 0.5 * dim1 * dim2;
}
}

public class Main {
public static void main(String[] args) {
rectangle rect = new rectangle(10,5);
triangle tri = new triangle(8,4);


System.out.println("Area of rectangle:" + rect.area());
System.out.println("Area of triangle:" + tri.area());
}
}


