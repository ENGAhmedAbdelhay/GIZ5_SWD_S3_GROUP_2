public class Main {
    public static void main(String[] args) {

        String[] members = {"Ahmed Reda", "Amr Khaled" , "Mohamed Mahmoud Taha", "Kerolos Elia" , "Hager Abdelrahim" , "Mai Husein"};
            for (int i = 0 ; i < members.length ; i++) {
                if (members[i] == "Ahmed Reda") {
                    System.out.println("Team Lead " + members[i]);
                } else {
                    System.out.println(members[i]);
                }
            }
       }
}