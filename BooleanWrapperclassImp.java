package Day_8;

public class BooleanWrapperclassImp {
    public static void main(String[] args) {
        boolean b1=Boolean.parseBoolean("true");
        boolean b2=Boolean.parseBoolean("False");
        System.out.println("parseBoolean b1: " + b1);
        System.out.println("parseBoolean b2: " + b2);

        Boolean boolObj1=Boolean.valueOf("true");
        Boolean boolObj2=Boolean.valueOf("False");

        System.out.println("valueOf boolObj1: " + boolObj1);
        System.out.println("valueOf boolObj2): " + boolObj2);

        boolean boolVal1 = boolObj1.booleanValue();
        boolean boolVal2 = boolObj2.booleanValue();

        System.out.println("\nbooleanValue Examples:");
        System.out.println("boolVal1: " + boolVal1);
        System.out.println("boolVal2: " + boolVal2);


        //Integer.compare(3, 5);
        System.out.println(Integer.compare(3, 5));
        System.out.println( new Integer(10).equals(10) );
        System.out.println(Integer.valueOf("abc"));
    }
}
