import java.util.Random;

public class TestResizeable {
    public static void main(String[] args) {
        
        Shape[] shapes = new Shape[3];
        shapes[0] = new Circle(5.0);
        shapes[1] = new Rectangle(4.0, 6.0);
        shapes[2] = new Square(3.0);

        Random rand = new Random();

        System.out.println("RESIZEABLE SHAPES TEST\n");
        for (Shape shape : shapes) {
            double percent = rand.nextInt(100) + 1;
            
            System.out.println("\nShape: " + shape.getClass().getSimpleName());
            System.out.println("Area before resize: " + shape.getArea());
            if (shape instanceof Resizeable) {
                ((Resizeable) shape).resize(percent);
                
                System.out.println("After resize " + percent + "%");
                System.out.println("Area after resize: " + shape.getArea());
            }
        }
    }
}