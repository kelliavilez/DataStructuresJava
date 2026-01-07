import java.util.Hashtable;

public class Main {
    public static void main(String[] args){

        // quick sort = moves smaller elements to left of a pivot.
        //              recursively divide array in 2 partitions
        // run-time complexity = Best case O(n log(n))
        //                       Average case O(n log(n))
        //                       Worst case O(n^2) if already sorted
        // space complexity    = O(log(n)) due to recursion
        // bucket = an indexed storage location for one or more Entries
        //          can store multiple Entries in case of a collision (linked similarly a LinkedList)
        // collision = hash function generates the same index for more than one key
        //             less collisions = more efficiency
        // Runtime complexity: Best Case O(1)
        //                     Worst Case O(n)

        Hashtable<String, String> table = new Hashtable<>(10); // new Hashtable<>(10, 0.5f);

        table.put("100", "Spongebob");
        table.put("123", "Patrick");
        table.put("321", "Sandy");
        table.put("555", "Squidward");
        table.put("777", "Gary");

        //table.remove(777);

        for (String key : table.keySet()){
            System.out.println(key.hashCode() % 10 + "\t" + key + "\t" + table.get(key));
        }

        /*
        Hashtable<Integer, String> table = new Hashtable<>(10); // new Hashtable<>(10, 0.5f);

        table.put(100, "Spongebob");
        table.put(123, "Patrick");
        table.put(321, "Sandy");
        table.put(555, "Squidward");
        table.put(777, "Gary");

        //table.remove(777);

        for (Integer key : table.keySet()){
            System.out.println(key.hashCode() % 10 + "\t" + key + "\t" + table.get(key));
        }
        */

    }
}
