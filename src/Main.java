import java.util.Iterator;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        MySet<Integer> mySet = new MySet<>();
        IO.println("isEmpty: " + mySet.isEmpty());
        IO.println("size: " + mySet.size());
        IO.println("=== add 1 ===");
        mySet.add(1);
        IO.println("size: " + mySet.size());
        IO.println("=== add 1 again ===");
        mySet.add(1);
        IO.println("size: " + mySet.size());
        mySet.add(2);
        mySet.add(3);
        mySet.add(4);
        IO.println("=== add 2, 3, 4 ===");
        IO.println("isEmpty: " + mySet.isEmpty());
        IO.println("size: " + mySet.size());
        IO.println("");
        IO.println("contains 1? : " + mySet.contains(1));
        IO.println("contains 5? : " + mySet.contains(5));
        IO.println("remove 1 : " + mySet.remove(1));
        IO.println("remove 5 : " + mySet.remove(5));
        IO.println("isEmpty: " + mySet.isEmpty());
        IO.println("size: " + mySet.size());
        IO.println("");

        IO.println("=== Each Value in mySet ===");
        Iterator iterator = mySet.iterator();
        while (iterator.hasNext()) {
            IO.println("Value in Set: " + iterator.next());
        }

        IO.println("");
        MySet<Integer> mySet2 = new MySet<>();
        mySet2.add(2);
        mySet2.add(3);
        mySet2.add(4);

        IO.println("=== mySet{2,3,4} containsAll mySet2 {2,3,4} ===");
        IO.println(mySet.containsAll(mySet2));
        IO.println("=== mySet{2,3,4} containsAll mySet2 {2,3,4,5} ===");
        mySet2.add(5);
        IO.println(mySet.containsAll(mySet2));
        mySet2.remove(5);

        IO.println("");
        IO.println("=== mySet{2,3,4} addAll mySet2 {2,3,4} ===");
        IO.println(mySet.addAll(mySet2));
        IO.println("=== mySet{2,3,4} addAll mySet2 {2,3,4,5} ===");
        mySet2.add(5);
        IO.println(mySet.addAll(mySet2));
        mySet2.remove(5);
        mySet.remove(5);

        IO.println("");
        IO.println("=== clear mySet2 ===");
        mySet2.clear();
        IO.println("=== mySet{2,3,4} removeAll mySet2 {} ===");
        IO.println(mySet.removeAll(mySet2));
        IO.println("mySet isEmpty: " + mySet.isEmpty());
        IO.println("mySet size: " + mySet.size());
        for(Object o : mySet){
            IO.println("Value in Set: " + o);
        }
        mySet2.add(2);
        mySet2.add(3);
        mySet2.add(4);
        mySet2.add(5);

        IO.println("=== mySet{2,3,4} removeAll mySet2 {2,3,4,5} ===");
        IO.println(mySet.removeAll(mySet2));
        IO.println("mySet isEmpty: " + mySet.isEmpty());
        IO.println("mySet size: " + mySet.size());
        for(Object o : mySet){
            IO.println("Value in Set: " + o);
        }

        IO.println("");
        IO.println("=== clear mySet2 ===");
        mySet2.clear();
        mySet.add(2);
        mySet.add(3);
        mySet.add(4);
        IO.println("=== mySet{2,3,4} retainAll mySet2 {} ===");
        IO.println(mySet.retainAll(mySet2));
        IO.println("mySet isEmpty: " + mySet.isEmpty());
        IO.println("mySet size: " + mySet.size());
        for(Object o : mySet){
            IO.println("Value in Set: " + o);
        }

        mySet2.add(2);
        mySet2.add(3);
        mySet.add(2);
        mySet.add(3);
        mySet.add(4);
        IO.println("=== mySet{2,3,4} retainAll mySet2 {2,3} ===");
        IO.println(mySet.retainAll(mySet2));
        IO.println("mySet isEmpty: " + mySet.isEmpty());
        IO.println("mySet size: " + mySet.size());
        for(Object o : mySet){
            IO.println("Value in Set: " + o);
        }

        IO.println("=== mySet{2,3} retainAll mySet2 {2,3} ===");
        IO.println(mySet.retainAll(mySet2));
        IO.println("mySet isEmpty: " + mySet.isEmpty());
        IO.println("mySet size: " + mySet.size());
        for(Object o : mySet){
            IO.println("Value in Set: " + o);
        }
    }
}
