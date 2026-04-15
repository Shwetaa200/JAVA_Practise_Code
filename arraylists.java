import java.util.ArrayList;
import java.util.Iterator;
import java.util.Collections;

class arraylists
{
    public static void main(String[] args)
    {
        ArrayList<Integer> list = new ArrayList<>();

        // Adding elements
        list.add(10);
        list.add(20);
        list.add(30);

        System.out.println("List: " + list);

        // Set element
        list.set(1, 50);
        System.out.println("After set: " + list);

        // Remove element
        list.remove(1); // remove by index
        System.out.println("After remove index: " + list);

        list.remove(Integer.valueOf(10)); // remove by value
        System.out.println("After remove value: " + list);

        // Size
        System.out.println("Size: " + list.size());

        // Searching
        System.out.println("Contains 20: " + list.contains(20));
        System.out.println("Index of 20: " + list.indexOf(20));
        System.out.println("Last index of 20: " + list.lastIndexOf(20));

        // Traversing using for-each
        System.out.println("For-each loop:");
        for(int num : list)
        {
            System.out.println(num);
        }

        // Traversing using Iterator
        System.out.println("Iterator:");
        Iterator<Integer> it = list.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }

        // Sorting
        Collections.sort(list);
        System.out.println("Sorted list: " + list);

        // Clear
        list.clear();
        System.out.println("After clear: " + list);

        // Check empty
        System.out.println("Is Empty: " + list.isEmpty());
    }
}