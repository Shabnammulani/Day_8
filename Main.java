package Day_8;

class Box1<T> {
    private T item;
    public void set(T item) {
        this.item = item;
    }
    public T get() {
        return item;
    }
}

public class Main {

    public static void main(String[] args) {
        // Box for Integer
        Box1<Integer> intBox1 = new Box1<>();
        intBox1.set(100);
        System.out.println("Integer value: " + intBox1.get());
        // Box for String
        Box1<String> strBox1 = new Box1<>();
        strBox1.set("Implementing Generics");
        System.out.println("String value: " + strBox1.get());

        // Box for Double
        Box1<Double> dVar = new Box1<>();
        dVar.set(3543.33);
        System.out.println("Double value: "+dVar.get());

    }

}
