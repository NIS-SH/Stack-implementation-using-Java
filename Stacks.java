import java.io.*;
import java.util.*;
class Stacks
{
    static Stack<Object> st = new Stack<Object>();
    static Scanner sc = new Scanner(System.in);
    public static void main()
    {
        int x, size=0;
        double v;
        String z;
        outer: while(true)
        {
            System.out.println("1. For entering elements in stack \n2. For removing elements \n3. Display stack \n4. For quitting");
            try{
                x = sc.nextInt();
            }
            catch(Exception e){
                System.out.println("Enter a valid number");
                continue outer;
            }
            if(x==4)
                break outer;
            else if(x==1) //Adding
            {
                System.out.println("Enter the numbers one by one: (type X to exit)");
                inner1: while(true)
                {
                    try{
                        z=sc.next();
                    }
                    catch (Exception e)
                    {
                        continue inner1;
                    }
                    try{
                        v= Double.parseDouble(z);
                    }
                    catch(Exception e){
                        break inner1;
                    }
                    st.push(v);
                    size++;
                }
            }
            else if(x==2)  //Removing 
            {
                inner2: while(true)
                {
                    if(st.empty()){
                    System.out.println("Stack is Empty, Add elements");
                    continue outer;
                    }
                    System.out.println("Pess X to remove (Press anything else to exit)");
                    char p;
                    try{
                    p=sc.next().charAt(0);
                    }
                    catch (Exception e){
                        System.out.println("Enter a valid character");
                        continue inner2;
                    }
                    if(p=='x'||p=='X'){
                        System.out.println("Removed Element= "+st.pop());
                        size--;
                    }
                    else 
                        break inner2;
                }
            }
            else if(x==3) //Printing
            {
                if(!st.empty()){
                    System.out.println("Current Stack: "+st);
                    System.out.println("Size: "+size);
                }
                else{
                    System.out.println("Stack is empty");
                }
            }
            else{
                System.out.println("Enter a valid number");
                continue outer;
            }
        }
    }
}