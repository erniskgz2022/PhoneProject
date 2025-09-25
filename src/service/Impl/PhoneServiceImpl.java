package service.Impl;

import db.Database;
import models.Phone;
import service.PhoneService;

import java.util.List;
import java.util.stream.Collectors;

public class PhoneServiceImpl implements PhoneService {

    @Override
    public String addPhone(Phone phone) {
        Database.phones.add(phone);
        return "Success add";
    }

    @Override
    public Phone getPhoneById(Long phoneId) {
        return Database.phones.stream().filter(p -> p.getId().equals(phoneId)).findFirst().orElse(null);
    }

    @Override
    public Phone updatePhoneNameById(Long phoneId, String newName) {
        return Database.phones.stream()
                .filter(p -> p.getId().equals(phoneId))
                .findFirst()
                .map(p -> { p.setName(newName); return p; })
                .orElse(null);
    }

    @Override
    public List<Phone> getAllPhones() {
        return Database.phones.stream().toList();
    }

    @Override
    public List<Phone> getAllPhonesByBrand(String brand) {
        return Database.phones.stream().filter(p -> p.getBrand().equals(brand)).collect(Collectors.toList());
    }

    @Override
    public void deletePhone(Long phoneId) {
        try {
            for (Phone phone : Database.phones) {
                if ( phone.getId().equals(phoneId)){
                    Database.phones.remove(phone);
                    System.out.println("Success deleted!!!");
                }
            }
            System.out.println("Not found with ID!!!!");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
