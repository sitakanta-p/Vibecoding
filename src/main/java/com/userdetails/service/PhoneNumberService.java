package com.userdetails.service;

import com.userdetails.entity.PhoneNumber;
import com.userdetails.entity.User;
import com.userdetails.repository.PhoneNumberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PhoneNumberService {
    
    @Autowired
    private PhoneNumberRepository phoneNumberRepository;
    
    public PhoneNumber createPhoneNumber(PhoneNumber phoneNumber) {
        return phoneNumberRepository.save(phoneNumber);
    }
    
    public PhoneNumber updatePhoneNumber(PhoneNumber phoneNumber) {
        return phoneNumberRepository.save(phoneNumber);
    }
    
    public Optional<PhoneNumber> findById(Long id) {
        return phoneNumberRepository.findById(id);
    }
    
    public List<PhoneNumber> findByUser(User user) {
        return phoneNumberRepository.findByUser(user);
    }
    
    public List<PhoneNumber> findByUserId(Long userId) {
        return phoneNumberRepository.findByUserId(userId);
    }
    
    public void deletePhoneNumber(Long id) {
        phoneNumberRepository.deleteById(id);
    }
    
    public List<PhoneNumber> findAll() {
        return phoneNumberRepository.findAll();
    }
}
