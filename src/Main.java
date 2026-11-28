public class Main {
    public static void main(String[] args) {
        Turtle joshua = new Turtle();
        for(int i = 0; i < 24; i++){
            joshua.forward(15);
            joshua.left(15);
        }
        joshua.home();
        joshua.forward(75);
        joshua.left(135);
        joshua.forward(75);
        joshua.home();

    }
}
