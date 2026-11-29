public class Main {
    public static void main(String[] args) {
        Turtle joshua = new Turtle();
        joshua.penColor("Dark green");
        for (int i = 0; i < 2; i++) {
            joshua.forward(300);
            joshua.left(90);
            joshua.forward(30);
            joshua.left(90);
        }
        joshua.up();
        joshua.left(90);
        joshua.forward(30);
        joshua.right(90);
        joshua.down();
        for(int j = 0; j < 3; j++){
            joshua.penColor("light green");
            joshua.left(60);
            joshua.forward(100.02325);
            joshua.right(120);
            joshua.forward(100.02325);
            joshua.left(60);
        }
        joshua.up();
        joshua.home();
        joshua.up();
        joshua.left(90);
        joshua.forward(30);
        joshua.right(90);
        joshua.forward(140);
        joshua.down();
        joshua.penColor("yellow");
        joshua.left(90);
        joshua.forward(200);
        joshua.right(90);
        joshua.forward(20);
        joshua.right(90);
        joshua.forward(200);
        joshua.right(90);
        joshua.forward(20);
        joshua.up();
        joshua.right(90);
        joshua.forward(200);
        joshua.down();
        for(int k = 0; k < 4; k++){
            joshua.penColor("red");
            joshua.forward(20);
            joshua.right(90);
        }
    }
}
