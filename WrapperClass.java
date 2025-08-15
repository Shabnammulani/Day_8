package Day_8;

public class WrapperClass {
    public static void main(String[] args) {
        //auto-boxing - Converting primitive data into obj
        int x=10;
        Integer ibox=x;
        System.out.println(ibox);

        int unbox=ibox;
        System.out.println(unbox);
    }
}
