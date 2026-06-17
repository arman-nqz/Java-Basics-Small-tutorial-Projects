public class Main {
    public static void main(String[] args) {


        Login<String> login = new Login<>("Arman_nqz", "1234567sd231sa");

        System.out.println("user name is: "+ login.getName() +
                "\nPassword is: " + login.getPassword());

        Person person = new Person();
        person.setName("James");
        person.setPassword("K1RG0ND3");

        Login<Person> login1 = new Login<>(person, person);
        System.out.println("\nLogin2 username is: "+ login1.getName().getName() +
                "\nLogin2 password is: "+ login1.getPassword().getPassword());
    }
}