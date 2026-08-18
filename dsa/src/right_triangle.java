public class right_triangle {
    static void main(){
        int n = 5;

        for(int row=1; row<=n; row++){
            for(int col=1; col<=row; col++ ) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
//variable col tha simple row k value k baraber col hai