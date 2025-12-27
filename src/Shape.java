public class Shape {

    int width;
    int height;
    int length;

    Shape() {
        width = 10;
        height = 10;
        length = 10;
    }

    Shape(int w, int h) {
        width = w;
        height = h;
        length = 0;
    }

    Shape(int w, int h, int l) {
        width = w;
        height = h;
        length = l;
    }

    Shape(Shape s) {
        width = s.width;
        height = s.height;
        length = s.length;
    }
}

