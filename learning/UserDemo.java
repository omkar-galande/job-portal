public class UserDemo {

    public static void main(String[] args) {

        User user1 = new User(
                1,
                "Amit",
                "amit@example.com"
        );

        User user2 = new Candidate(
                101,
                "Rahul",
                "rahul@example.com",
                7.95,
                1
        );

        System.out.println("===== User 1 =====");

        user1.displayDetails();
        System.out.println("Role: " + user1.getRole());

        System.out.println("\n===== User 2 =====");

        user2.displayDetails();
        System.out.println("Role: " + user2.getRole());
    }
}