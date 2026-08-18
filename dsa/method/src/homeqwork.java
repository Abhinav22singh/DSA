public class homeqwork {
    static void PRINTWELCOME(){
        System.out.println("welocome to the welcome printing method ");
    }
    static void sum(int x , int y){
        System.out.println(x+y);
    }
    static void ISEVEN(int x){
        if(x%2==0){
            System.out.println("even number");
        }else{
            System.out.println("odd");
        }
    }

    static void GETMAXIMUM(int a,int b){
        if(a>b){
            System.out.println("a is greater than b");
        }else{
            System.out.println("b is greater than a");
        }
    }

    static void CALCULATEPERCENTAGE(float obtained , float total){
        System.out.println("your percentage "+(obtained/total) * 100 +"%");
    }


    public static void main(String[] args){
        CALCULATEPERCENTAGE(80,100);
//        GETMAXIMUM(10,6);
//        ISEVEN(8);
//        sum(3,6);
//        PRINTWELCOME();
    }
}
