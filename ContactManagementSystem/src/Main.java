import com.entity.Contact;
import com.service.Operations;

import java.util.Scanner;

public class Main {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        Operations op = new Operations();
        int ch = 0;
        while (ch != 8) {
            System.out.println("1. Add contact\n" +
                    "2. Update contact\n" +
                    "3. Delete contact\n" +
                    "4. Search contact\n" +//print search history using stack-> Maintain search history using stack
                    "5. Display all contacts(Ascending order)\n" +//BST
                    "6. Display all contacts\n" +// Use recursion to traverse and print contacts in reverse order
                    "7. Display all\n" +
                    "8. Exit\n");
            System.out.println("Enter option: ");
            ch = sc.nextInt();
            switch (ch) {
                case 1:
                    op.recentlyAddedContacts();
                    System.out.println("Enter Name: ");
                    String name = sc.next();
                    System.out.println("Enter contact number: ");
                    Long contactNumber = sc.nextLong();
                    op.addContact(name, contactNumber);
                    break;
                case 2:
                    System.out.println("Enter Name: ");
                    String nm = sc.next();
                    System.out.println("Enter contact number");
                    Long cont = sc.nextLong();
                    op.updateContact(nm, cont);
                    break;
                case 3:
                    System.out.println("Enter Name: ");
                    String nm1 = sc.next();
                    op.deleteContact(nm1);
                    break;
                case 4:
                    op.recentSearch();
                    System.out.println("Search by(name/number): ");
                    String type = sc.next();
                    System.out.println("Enter name/number: ");
                    String data = sc.next();
                    Contact contact = op.searchContact(type, data);
                    if (contact != null) {
                        System.out.println("Name: " + contact.getName());
                        System.out.println("Contact: " + contact.getContactNum());
                        System.out.println("---------------------");
                    } else {
                        System.out.println("Contact not found!");
                    }
                    break;
                case 5:
                    op.displayInAplhabeticalOrder();
                    break;
                case 6:
                    op.displayContactsUsingRecursion();
                    break;
                case 7:
                    op.displayAllContact();
                    break;
                case 8:
                    break;
                default:
                    System.out.println("Invalid option!");
                    break;
            }
        }
    }
}