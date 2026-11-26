public class CommandLineArgument {

    //  Command line Argument in java  Java are values passed to a program when it is launched from the command Line.
    // Run this code via Command line Follow this step in terminal or any command line 
    // ? 1 javac For compile the file 
    // ? pass the argument value like this (I.e: java CommandLineArgument Sumit Bhujel ) Output Will be : Sumit  Another args is Bhujel
    public static void main(String[] args) {
        if(args.length >0){
            IO.println(args[0]+"  Another args is "+ args[1]);
        }else{
            IO.println("No argument here ");
        }
    }
}
