package service.Impl;

import db.Database;
import models.Contact;
import models.Phone;
import service.ContactService;

import java.util.Comparator;
import java.util.List;

public class ContactServiceImpl implements ContactService {
    @Override
    public String addContactToPhone(Long phoneId, Contact contact) {
        try {
            for (Phone phone : Database.phones) {
                if (phone.getId().equals(phoneId)){
                    phone.getContacts().add(contact);
                    return "Success added";
                }
            }
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public Contact findContactByName(Long phoneId, String contactName) {
        return Database.phones.stream()
                .filter(p -> p.getId().equals(phoneId))
                .flatMap(p -> p.getContacts().stream())
                .filter(c -> c.getName().equals(contactName))
                .findFirst().orElse(null);
    }

    @Override
    public Contact findContactByNumber(Long phoneId, String phoneNumber) {
        return Database.phones.stream()
                .filter(p -> p.getId().equals(phoneId))
                .flatMap(p -> p.getContacts().stream()
                .filter(c -> c.getPhoneNumber().equals(phoneNumber)))
                .findFirst().orElse(null);
    }

    @Override
    public List<Contact> sortContactsByName(Long phoneId) {
        return Database.phones.stream()
                .filter(p -> p.getId().equals(phoneId))
                .flatMap(p -> p.getContacts().stream()
                .sorted(Comparator.comparing(Contact::getName))).toList();
    }

    @Override
    public void deleteContactByNameFromPhone(Long phoneId, String contactName) {
        try {
            for (Phone phone : Database.phones) {
                if (phone.getId().equals(phoneId)){
                   phone.getContacts().removeIf(contact -> contact.getName().equals(contactName));
                   break;
                }
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
