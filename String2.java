package Lessons.StringClass;

public class String2
{
    public static void main(String[]args)
    {
        String s1 = new String("Hello");
        String s2 = new String(" Hello");

        System.out.println(s1.equals(s2)); //sunMicroSystem already modified .equals() for us in StringClass
        //comparing property values

        //s1=s2; if you put this line then they will be the same

        if (s1==s2) // comparing memory address
            System.out.println("Both objects have same reference");
        else
            System.out.println("Both objects have different reference");

        System.out.println(s1); //prints property because .String() is already modified by sunMicroSystem
        System.out.println(s2);
    }
}
