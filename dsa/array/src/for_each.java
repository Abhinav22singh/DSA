import java.util.Scanner;

public class for_each {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int arr[] = new int[5];
        int n = arr.length;

//        int arr[] = {10, 20, 30, 40, 50};
//
//        for (int val : arr) {
//            System.out.println(val);
//        }

        for(int i=0 ; i<=n-1 ; i++){
            System.out.println("enter number" +" " + i);
            arr[i]=sc.nextInt();
        }

        for(int val:arr){
            System.out.println(val);
        }
    }
}