import java.util.*;
class Sum
{
    static Scanner sc=new Scanner(System.in);
    public static int sum(String str)
    {
        int sum=0;
        for (int i=0;i<str.length();i++)
        {
            char ch=str.charAt(i);
            if (ch>=48 && ch<=57)
                sum=sum+(ch-48);
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println("enter the string:");
        String str=sc.nextLine();
        System.out.println("the result is"+sum(str));
    }
}
