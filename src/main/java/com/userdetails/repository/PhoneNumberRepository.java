package com.userdetails.repository;

import com.userdetails.entity.PhoneNumber;
import com.userdetails.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PhoneNumberRepository extends JpaRepository<PhoneNumber, Long> {
    List<PhoneNumber> findByUser(User user);
    List<PhoneNumber> findByUserId(Long userId);
}
