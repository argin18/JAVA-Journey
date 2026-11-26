import java.util.Scanner;

public class ArrayTraversalReverse {
    void  main()
    {
        Scanner in = new Scanner(System.in);
        int n=in.nextInt();
        int[] arr=new int[n];


        for(int i=0; i<n; i++)
        {
            arr[i]=in.nextInt();
        }

        ArrayTraversal(n, arr);

        in.close();
    }

    static void ArrayTraversal(int n, int[] arr)
    {
        
        for(int i=arr.length -1; i>=0; i--)
        {
            IO.print(arr[i] +" ");
        }
    }
}
