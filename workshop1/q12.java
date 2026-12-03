
package workshop1;

class Rectangle {

    double width;
    double height;

    // Constructor
    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Overriding toString() method
    @Override
    public String toString() {
        return "Rectangle Width: " + width +
               "\nRectangle Height: " + height;
    }
}

public class q12 {

    public static void main(String[] args) {

        Rectangle rectangle1 = new Rectangle(10.5, 5.5);

        System.out.println(rectangle1);
    }
}


