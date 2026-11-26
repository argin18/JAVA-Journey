public class PrimefactorialInSort {
    void main (){
        int number=100;
      
        for(int i=2; i<=number; i++){
            while(number%i==0){
                IO.print(i+" ");
                number=(number/i);
            }
        }
    }
}
