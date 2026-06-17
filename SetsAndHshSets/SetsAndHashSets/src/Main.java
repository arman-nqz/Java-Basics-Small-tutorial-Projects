import java.util.*;

public class Main {
    public static void main(String[] args) {

        int count[] = {3,99,5,7,12,1,54};
        Set<Object> set = new HashSet<>();

        set.add("Iran");
        set.add("Turkey");
        set.add("Emirate");
        set.add("Germany");
        set.add("Netherlands");
//        try{
//            for(int i=0; i< count.length; i++){
//                set.add(count[i]);
//            }
            TreeSet treeSet = new TreeSet(set);
//            System.out.println(treeSet);

        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("Potato");
        linkedHashSet.add("Tomato");
        linkedHashSet.add("Garlic");
        linkedHashSet.add("Onion");
        linkedHashSet.add("Pepper");

        Iterator<String> iterator = linkedHashSet.iterator();
        while(iterator.hasNext()) {
            System.out.println("Items: "+iterator.next());
        }

        System.out.println(linkedHashSet);























//            System.out.println("Set: " + set);
//            System.out.println("Set length is: "+ set.size());
//
//            if(set.contains(3)){
//                System.out.println("3 is in the set");
//            }else System.out.println("3 is not in the set");
//        }catch (Exception e){}

    }
}