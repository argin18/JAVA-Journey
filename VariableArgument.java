// ? Variable argument in java in Java allow methods to accept a variable number of parameters using a simplified syntax.
// ? it helps to pass multiple value without using polymorphism.
 
public class VariableArgument {
    
    void main(){
       
        Example.Names("Sumit", "Sujit");
        Example.Names("Sumit");
        Example.Names("Sumit", "Shrinkhala", "Sujit", "Sujata");
    }
}


class Example {
    static void Names (String... names){

        for(String i: names){
            IO.print(i+" ");
        }
        IO.println();
    }
}
