package Day_8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class FrameworkExample {
    public static void main(String[] args) {
        List<String> names=new ArrayList<>();

        names.add("Steven");
        names.add("Turner");
        names.add("Scott");
        names.add("Alice");
        System.out.println("Before Sorting Array: "+names);

        Collections.sort(names);
        System.out.println("After Sorting Array: "+names);
    }
}
