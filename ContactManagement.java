import java.util.Scanner;
public class ContactManagement {
  public static void main(String[] args) {
  Scanner input = new Scanner(System.in);
    String[] names = {"Ada Okafor", "Chidi Eze", "Amaka Bello"};
        String[] phones = {"08031234567", "08059876543", "08123456789"};
        String[] emails = {"ada@example.com", "chidi@example.com", "amaka@example.com"};

        int choice;
        do {
            System.out.println("1. Display contacts");
            System.out.println("2. View contact details");
            System.out.println("3. Search contact");
            System.out.println("4. Exit");

            System.out.print("Choose: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                for (int i = 0; i < names.length; i++)
                    System.out.println(names[i]);

            } else if (choice == 2) {
                System.out.print("Enter contact number: ");
                int number = input.nextInt();
                int i = number - 1;

                if (number >= 1 && number <= names.length) {
                    System.out.println(names[i] +  phones[i] + emails[i]);
                } else {
                    System.out.println("Invalid number");
                }

            } else if (choice == 3) {
                System.out.print("Enter name: ");
                String search = input.nextLine();
                boolean available = false;

                for (int i = 0; i < names.length; i++) {
                    if (names[i].equalsIgnoreCase(search)) {
                        System.out.println(names[i] + "" + phones[i] +"" + emails[i]);
                        available = true;
                    }
                }

                if (!available) System.out.println("Contact is not available");
            } else if (choice == 4) {
                System.out.println("Thank you!");
            } else {
                System.out.println("Invalid option");
            }
    } while (choice != 4);
        input.close();
  }
}
