package tests;

public class Grid {
    private int width;
    private int height;

    public Grid(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void draw(){
        for (int r = 0; r < this.height; ++r){
            for (int c = 0; c < this.width; ++c){
                System.out.print('#');
            }
            System.out.println();
        }
    }

    public static void main() {
        Grid grid = new Grid(16, 9);
        grid.draw();
    }
}