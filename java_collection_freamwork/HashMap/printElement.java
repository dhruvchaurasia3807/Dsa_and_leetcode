package java_collection_freamwork.HashMap;
import java.util.HashMap;

public class printElement {
    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        // Adding elements
        map.put(101, "syam");
        map.put(102, "Aman");
        map.put(103, "ramu");

        System.out.println(map);
    }
}

// output:
// {101=syam, 102=Aman, 103=ramu}
