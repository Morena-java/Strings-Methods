//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    // Types of String Methods
        // Strings are immutable (Cannot be changed)

        String name = "Liverpool";
        String name2 = "Slot is Boss";


//   Name3 cannot be printed due to Immutability and Mutability
        String name3 = name.concat(   "Are Losers under SLOT");
        name3.concat("BAD SEASON");
        System.out.println(name3);

        System.out.println(name.toUpperCase());
        System.out.println(name2.toLowerCase());
        System.out.println(name3);
        System.out.println("################");

        System.out.println(name.concat(name2));




        // Difference between counting when it is indexes and Java.

        System.out.println(name.length());
        System.out.println(name2.length());
        System.out.println(name3.toLowerCase());

        System.out.println("Liverpool".contains("Liverpool"));


        System.out.println(name.charAt(9));
        System.out.println(name2.charAt(12));


        // code on line 17 & 18 would not compile due to reason of java counting from 0

    }
}