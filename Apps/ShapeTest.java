public class ShapeTest {
  public static void main(String[] args) {
    Circle c = new Circle();
    System.out.println("subclass circle's radius is " + c.radius);

    Shape s = new Circle();
    System.out.println("With shape's reference" + s.radius);
  }
}
