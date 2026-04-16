import java.util.Scanner;
class CylinderSurfaceArea{
public static void main(String []args){
Scanner s = new Scanner(System.in);

double area;

System.out.println("Enter the Height of the cylinder:");
double height = s.nextDouble();

System.out.println("Enter the Radius of the cylinder:");
double radius = s.nextDouble();

final double pi = 3.14;

area = (2*pi*radius*height) + (2*pi*radius*radius);
System.out.println("The Area of the Cylinder is : " + area);
}
}