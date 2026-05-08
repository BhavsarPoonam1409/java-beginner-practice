public class Smallest_no {
    public static void main(String[]args){
        int a = 14;
        int b = 9;
        int c = 1;

        if(a<b && a<c){
            //b ae a thi nano che c ae a thi nano che 
            System.out.println("A is smallest number");
        }
        else if(b<a && b<c){
            System.out.println("B is smallest number");
        }
        else{
            System.out.println("c is smallest number ");
        }
    }
}
