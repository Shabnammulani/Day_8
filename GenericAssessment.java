package Day_8;

class Box<T>{
    private T length;
    private T breadth;
    private T radius;;

    public Box(T length,T breadth,T radius){
        this.length = length;
        this.breadth = breadth;
        this.radius = radius;
    }

    public  T getLength(){
        return length;
    }
    public T getBreadth(){
        return breadth;
    }
    public T getRadius(){
        return radius;
    }

}
public class GenericAssessment {
    public static void main(String[] args) {

        Box<Integer> rectangle = new Box<>(10, 5,0);
        int rectLength = rectangle.getLength();
        int rectBreadth = rectangle.getBreadth();
        int areaOfRectangle = rectLength * rectBreadth;
        System.out.println("1. Area of Rectangle: " + areaOfRectangle);

        Box<Double> circle = new Box<>(0.0, 0.0, 7.5);
        double radius = circle.getRadius();
        double areaCircle = Math.PI * radius * radius;
        System.out.println("2. Area of Circle: " + areaCircle);

        Box<Float> square = new Box<>(4.5f, 0f, 0f); // only length needed
        float side = square.getLength();
        float perimeter = 4 * side;
        System.out.println("3. Perimeter of Square: " + perimeter);

        Box<Double> triangle=new Box<>(5.0,10.0,0.0);
        double areaOfTriangle= triangle.getLength()*triangle.getBreadth();
        System.out.println("4. Area of Triangle (Double): " + areaOfTriangle);

        Box<String> textBox = new Box<>("Above", "are", "the examples");
        System.out.println(textBox.getLength() + " " + textBox.getBreadth() + " " + textBox.getRadius() + " of Generic class using String.");


    }
}
