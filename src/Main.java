import models.Contact;
import models.Phone;
import service.ContactService;
import service.Impl.ContactServiceImpl;
import service.Impl.PhoneServiceImpl;
import service.PhoneService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PhoneService phoneService = new PhoneServiceImpl();
        ContactService contactService = new ContactServiceImpl();

        while (true){
            System.out.println("""
                    ~~~~~~Phone Menu~~~~~~~
                    1 - Add Phone
                    2 - Get Phone by ID
                    3 - Update Phone Name By ID
                    4 - Get All Phones
                    5 - Get All Phones By Grand
                    6 - Delete Phone
                    ~~~~~~Contact Menu~~~~~~
                    7 - Add Contact to Phone
                    8 - Find Contact By Name
                    9 - Find Contact By Number
                    10 - Sort Contacts By Name
                    11 - Delete Contact By Name From Phone
                    """);

            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice){
                case 1 -> {
                    System.out.print("Write name: ");
                    String pName =sc.nextLine();
                    System.out.print("Write brand: ");
                    String bName = sc.nextLine();
                    Phone phone = new Phone(pName,bName);
                    System.out.println(phoneService.addPhone(phone));
                }
                case 2 -> {
                    System.out.print("Write ID: ");
                    Long id = sc.nextLong();
                    System.out.println(phoneService.getPhoneById(id));
                }
                case 3 -> {
                    System.out.print("Write ID: ");
                    Long pId = sc.nextLong();
                    sc.nextLine();
                    System.out.print("New Name: ");
                    String name = sc.nextLine();
                    Phone phone = phoneService.updatePhoneNameById(pId,name);
                    if (phone != null) {
                        System.out.println("Success updated!");
                    } else {
                        System.out.println("No found with ID!");
                    }
                }
                case 4 -> {
                    System.out.println(phoneService.getAllPhones());
                }
                case 5 -> {
                    System.out.print("Write brand: ");
                    String brand = sc.nextLine();
                    System.out.println(phoneService.getAllPhonesByBrand(brand));
                }
                case 6 -> {
                    System.out.print("Write ID: ");
                    Long dId = sc.nextLong();
                    phoneService.deletePhone(dId);
                }
                case 7 -> {
                    System.out.print("Write ID: ");
                    Long pId = sc.nextLong();
                    sc.nextLine();
                    System.out.print("Write Contact Name: ");
                    String cName = sc.nextLine();
                    System.out.print("Write phone number: ");
                    String pNo = sc.nextLine();
                    Contact contact = new Contact(cName,pNo);
                    System.out.println(contactService.addContactToPhone(pId, contact));
                }
                case 8 -> {
                    System.out.print("Write ID: ");
                    Long pId = sc.nextLong();
                    sc.nextLine();
                    System.out.print("Write name: ");
                    String cName = sc.nextLine();
                    System.out.println(contactService.findContactByName(pId, cName));
                }
                case 9 -> {
                    System.out.print("Write ID: ");
                    Long pId = sc.nextLong();
                    sc.nextLine();
                    System.out.print("Write phone number: ");
                    String pNo = sc.nextLine();
                    System.out.println(contactService.findContactByNumber(pId, pNo));
                }
                case 10 -> {
                    System.out.print("Write ID: ");
                    Long pId = sc.nextLong();
                    System.out.println(contactService.sortContactsByName(pId));
                }
                case 11 -> {
                    System.out.print("Write ID: ");
                    Long dId = sc.nextLong();
                    sc.nextLine();
                    System.out.print("Write Name: ");
                    String cName = sc.nextLine();
                    contactService.deleteContactByNameFromPhone(dId,cName);
                    System.out.println("success deleted");
                }
                default -> {
                    System.out.println("Programing exit");
                }
            }
        }
    }
}