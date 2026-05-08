public class prime_no {
    public static void main(String[]args){
        //prime number means woh khudse divide hoo aur 1 se devide hoo(itself)
        // 5 / 1  ---- 5/5
        //loop 1 to 7 number mese 7 sabko check krega
        //7/1 --- 7/2 --- 7/3 --- 7/4 --- 7/5 --- 7/6 --- 7/7
        //7/1 =7 ---- 7/7 = 7 prime number 
        int num = 7;
        int count = 0;
        for(int i=1; i<=num; i++){
            // num % i matlb 7 divide hogha 1 se 2 se 3 se 4 se 5 se  6 se and last me 7 se
            // ==  0 matlb reminder 0 aana chayiye toh woh propley devide hua hain remoder 0 aaye toh
            if(num % i == 0){
                count++;
            }
            
        }
        if(count == 2){
            System.out.println("prime number");
        }
        else{
            System.out.println("not prime number");
        }
    }
}

//Done with 8 qus 
//1 hour 46 min ----> 01:46:28
