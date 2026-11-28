public class Main {
    public static void main(String[] args) {
        Turtle joshua = new Turtle();
        double size = 150;
//        loop สร้าวรูปวงกลมสลับกัน 2 าี
        for(int i = 0; i < 24; i++){
            if(i%2 == 0){
                joshua.penColor("cyan");
                joshua.forward(15);
                joshua.left(15);
            }else{
                joshua.penColor("midnight blue");
                joshua.forward(15);
                joshua.left(15);
            }
        }
        joshua.up();
        joshua.forward(120);
        joshua.down();
//        loop สำหรับสามเหลี่ยม
        for(int j = 0; j < 3; j++){
            joshua.forward(120);
            joshua.left(120);
        }
        joshua.up();
        joshua.forward(240);
        joshua.down();
        joshua.penColor("dark green");
//        loop สร้างสี่เหลี่ยม
        for(int k = 0; k < 4; k++){
            joshua.forward(120);
            joshua.left(90);
        }
        joshua.up();
        joshua.right(90);
        joshua.forward(120);
        joshua.down();
//        loop สามเหลี่ยมสำหรับรูปดาวเดวิด
        for (int i = 0; i < 3; i++) {
            joshua.penColor("violet");
            joshua.forward(size);
            joshua.left(120);
        }


        joshua.up();
        joshua.left(90);
        joshua.forward(size / Math.sqrt(3)); // เลื่อนขึ้นไป 2/3 ของความสูงสามเหลี่ยม
        joshua.right(90);
        joshua.down();

// loop สามเหลี่ยมสำหรับรูปดาวเดวิด 2
        for (int i = 0; i < 3; i++) {
            joshua.penColor("purple");
            joshua.forward(size);
            joshua.right(120);
        }



    }
}
