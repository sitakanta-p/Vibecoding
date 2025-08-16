package com.userdetails.service;

import com.userdetails.entity.EmailAddress;
import com.userdetails.entity.User;
import com.userdetails.repository.EmailAddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmailAddressService {
    
    @Autowired
    private EmailAddressRepository emailAddressRepository;
    
    public EmailAddress createEmailAddress(EmailAddress emailAddress) {
        return emailAddressRepository.save(emailAddress);
    }
    
    public EmailAddress updateEmailAddress(EmailAddress emailAddress) {
        return emailAddressRepository.save(emailAddress);
    }
    
    public Optional<EmailAddress> findById(Long id) {
        return emailAddressRepository.findById(id);
    }
    
    public List<EmailAddress> findByUser(User user) {
        return emailAddressRepository.findByUser(user);
    }
    
    public List<EmailAddress> findByUserId(Long userId) {
        return emailAddressRepository.findByUserId(userId);
    }
    
    public void deleteEmailAddress(Long id) {
        emailAddressRepository.deleteById(id);
    }
    
    public List<EmailAddress> findAll() {
        return emailAddressRepository.findAll();
    }
}
