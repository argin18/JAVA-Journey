public class TrianglePattern {
    void main() {
        int num = 4;
        for (int i = 1; i <= num; i++) {
            for (int j = 1; j <= num; j++) {
                if (j==1 || j==i || i==num) {
                    IO.print("*");
                    
                }else{
                    IO.print(" ");
                }
                IO.print(" ");

            }
            IO.println(" ");
        }
    }
}
