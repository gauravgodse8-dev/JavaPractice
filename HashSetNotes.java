
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.Iterator;

public class HashSetNotes {

    public static void main(String[] args) {

        HashSet<String> fruits = new HashSet<>();

        HashSet<String> colors =
                new HashSet<>(Arrays.asList("Red", "Green", "Blue"));

        HashSet<Integer> numbers = new HashSet<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        System.out.println("After add(): " + fruits);

        boolean addedAgain = fruits.add("Apple");
        System.out.println("Was duplicate Apple added? " + addedAgain);
        System.out.println("HashSet after duplicate add: " + fruits);

        HashSet<String> moreFruits =
                new HashSet<>(Arrays.asList("Orange", "Grapes", "Apple"));

        fruits.addAll(moreFruits);
        System.out.println("After addAll(): " + fruits);

        System.out.println("Contains Mango? " + fruits.contains("Mango"));
        System.out.println("Contains Kiwi? " + fruits.contains("Kiwi"));

        boolean removed = fruits.remove("Banana");
        System.out.println("Was Banana removed? " + removed);
        System.out.println("After remove(): " + fruits);

        System.out.println("Number of fruits: " + fruits.size());

        System.out.println("Is fruits HashSet empty? " + fruits.isEmpty());

        HashSet<String> temporarySet =
                new HashSet<>(Arrays.asList("One", "Two", "Three"));

        temporarySet.clear();
        System.out.println("After clear(): " + temporarySet);
        System.out.println("Is temporarySet empty? " + temporarySet.isEmpty());

        System.out.println("Printing fruits using for-each:");

        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        System.out.println("Printing using Iterator:");

        Iterator<String> iterator = fruits.iterator();

        while (iterator.hasNext()) {
            String fruit = iterator.next();
            System.out.println(fruit);
        }

        HashSet<Integer> marks =
                new HashSet<>(Arrays.asList(10, 20, 30, 40, 50));

        marks.removeAll(Arrays.asList(20, 40));
        System.out.println("After removeAll(): " + marks);

        HashSet<Integer> scores =
                new HashSet<>(Arrays.asList(10, 20, 30, 40, 50));

        scores.retainAll(Arrays.asList(20, 40, 60));
        System.out.println("After retainAll(): " + scores);

        HashSet<String> requiredSkills =
                new HashSet<>(Arrays.asList("Java", "SQL", "HTML"));

        System.out.println("Contains Java and SQL? "
                + requiredSkills.containsAll(Arrays.asList("Java", "SQL")));

        @SuppressWarnings("unchecked")
        HashSet<String> copiedFruits = (HashSet<String>) fruits.clone();

        System.out.println("Copied HashSet: " + copiedFruits);

        String[] fruitArray = fruits.toArray(new String[0]);

        System.out.println("Elements in array:");

        for (String fruit : fruitArray) {
            System.out.println(fruit);
        }

        HashSet<String> nullableSet = new HashSet<>();

        nullableSet.add(null);
        nullableSet.add(null);
        nullableSet.add("Java");

        System.out.println("HashSet with null: " + nullableSet);
        System.out.println("Number of elements: " + nullableSet.size());

        HashSet<Integer> setA =
                new HashSet<>(Arrays.asList(1, 2, 3, 4));

        HashSet<Integer> setB =
                new HashSet<>(Arrays.asList(3, 4, 5, 6));

        HashSet<Integer> union = new HashSet<>(setA);
        union.addAll(setB);

        System.out.println("Union: " + union);

        HashSet<Integer> intersection = new HashSet<>(setA);
        intersection.retainAll(setB);

        System.out.println("Intersection: " + intersection);

        HashSet<Integer> difference = new HashSet<>(setA);
        difference.removeAll(setB);

        System.out.println("Difference (A - B): " + difference);

        HashSet<Integer> setC =
                new HashSet<>(Arrays.asList(1, 2, 3));

        HashSet<Integer> setD =
                new HashSet<>(Arrays.asList(3, 2, 1));

        System.out.println("Are setC and setD equal? " + setC.equals(setD));

        Set<String> linkedSet = new LinkedHashSet<>();

        linkedSet.add("C");
        linkedSet.add("A");
        linkedSet.add("B");

        System.out.println("LinkedHashSet: " + linkedSet);

        Set<String> treeSet = new TreeSet<>();

        treeSet.add("C");
        treeSet.add("A");
        treeSet.add("B");

        System.out.println("TreeSet: " + treeSet);

        System.out.println("Colors: " + colors);
    }
}
