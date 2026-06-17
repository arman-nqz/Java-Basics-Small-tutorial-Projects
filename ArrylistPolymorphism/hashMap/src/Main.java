import java.util.HashMap;

public class Main{
    public static void main(String[] args){

        HashMap<String, Integer> usersAge = new HashMap<>();

        usersAge.put("Arman", 24);
        usersAge.put("Isabella", 22);
        usersAge.put("Sobhan", 27);

        System.out.println(usersAge.entrySet());
        System.out.println(usersAge.keySet());
        System.out.println(usersAge.values());
        System.out.println();
//        usersAge.remove("Arman");
        usersAge.replace("Arman", 30);
        System.out.println(usersAge.entrySet());

        HashMap<Integer,String> studentID = new HashMap<>();
        studentID.put(321412, "Arman Naghizadeh");
        studentID.put(312341, "Hossan Perfecto");
        System.out.println(studentID.entrySet());

        /*
        HashMap users = new HashMap<>();

        users.put("Arman", 25);
        users.put("Annie", 21);

        if (users.containsKey("Arman")) {
            System.out.println("Key found.");
        } else {
            System.out.println("Key not found!");
        }
        System.out.println(users.get("Arman"));
        System.out.println(users.values());
        System.out.println(users.entrySet());
        System.out.println(users.keySet());
         */
    }
}