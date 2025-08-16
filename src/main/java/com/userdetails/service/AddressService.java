package com.userdetails.service;

import com.userdetails.entity.Address;
import com.userdetails.entity.User;
import com.userdetails.repository.AddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AddressService {
    
    @Autowired
    private AddressRepository addressRepository;
    
    public Address createAddress(Address address) {
        return addressRepository.save(address);
    }
    
    public Address updateAddress(Address address) {
        return addressRepository.save(address);
    }
    
    public Optional<Address> findById(Long id) {
        return addressRepository.findById(id);
    }
    
    public List<Address> findByUser(User user) {
        return addressRepository.findByUser(user);
    }
    
    public List<Address> findByUserId(Long userId) {
        return addressRepository.findByUserId(userId);
    }
    
    public void deleteAddress(Long id) {
        addressRepository.deleteById(id);
    }
    
    public List<Address> findAll() {
        return addressRepository.findAll();
    }
}
