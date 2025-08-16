package com.userdetails.repository;

import com.userdetails.entity.EmailAddress;
import com.userdetails.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmailAddressRepository extends JpaRepository<EmailAddress, Long> {
    List<EmailAddress> findByUser(User user);
    List<EmailAddress> findByUserId(Long userId);
}
