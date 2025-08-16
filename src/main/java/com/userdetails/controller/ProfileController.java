package com.userdetails.controller;

import com.userdetails.entity.*;
import com.userdetails.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.util.Optional;

@Controller
public class ProfileController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private PhoneNumberService phoneNumberService;
    
    @Autowired
    private EmailAddressService emailAddressService;
    
    @Autowired
    private AddressService addressService;
    
    @GetMapping("/profile")
    public String showProfile(Authentication authentication, Model model) {
        String username = authentication.getName();
        Optional<User> userOpt = userService.findByUsername(username);
        
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            model.addAttribute("user", user);
            model.addAttribute("phoneNumbers", phoneNumberService.findByUser(user));
            model.addAttribute("emailAddresses", emailAddressService.findByUser(user));
            model.addAttribute("addresses", addressService.findByUser(user));
            model.addAttribute("newPhoneNumber", new PhoneNumber());
            model.addAttribute("newEmailAddress", new EmailAddress());
            model.addAttribute("newAddress", new Address());
            return "profile/profile";
        }
        
        return "redirect:/login";
    }
    
    @PostMapping("/profile/update")
    public String updateProfile(@Valid @ModelAttribute("user") User user,
                              BindingResult result,
                              Authentication authentication,
                              RedirectAttributes redirectAttributes) {
        
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", "Please correct the errors");
            return "redirect:/profile";
        }
        
        try {
            String username = authentication.getName();
            Optional<User> currentUserOpt = userService.findByUsername(username);
            
            if (currentUserOpt.isPresent()) {
                User currentUser = currentUserOpt.get();
                user.setId(currentUser.getId());
                user.setUsername(currentUser.getUsername()); // Don't allow username change
                
                userService.updateUser(user);
                redirectAttributes.addFlashAttribute("success", "Profile updated successfully!");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error updating profile: " + e.getMessage());
        }
        
        return "redirect:/profile";
    }
    
    @PostMapping("/profile/phone/add")
    public String addPhoneNumber(@Valid @ModelAttribute("newPhoneNumber") PhoneNumber phoneNumber,
                               BindingResult result,
                               Authentication authentication,
                               RedirectAttributes redirectAttributes) {
        
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("phoneError", "Please correct the phone number errors");
            return "redirect:/profile";
        }
        
        try {
            String username = authentication.getName();
            Optional<User> userOpt = userService.findByUsername(username);
            
            if (userOpt.isPresent()) {
                phoneNumber.setUser(userOpt.get());
                phoneNumberService.createPhoneNumber(phoneNumber);
                redirectAttributes.addFlashAttribute("success", "Phone number added successfully!");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error adding phone number: " + e.getMessage());
        }
        
        return "redirect:/profile";
    }
    
    @PostMapping("/profile/phone/delete/{id}")
    public String deletePhoneNumber(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            phoneNumberService.deletePhoneNumber(id);
            redirectAttributes.addFlashAttribute("success", "Phone number deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error deleting phone number: " + e.getMessage());
        }
        
        return "redirect:/profile";
    }
    
    @PostMapping("/profile/email/add")
    public String addEmailAddress(@Valid @ModelAttribute("newEmailAddress") EmailAddress emailAddress,
                                BindingResult result,
                                Authentication authentication,
                                RedirectAttributes redirectAttributes) {
        
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("emailError", "Please correct the email address errors");
            return "redirect:/profile";
        }
        
        try {
            String username = authentication.getName();
            Optional<User> userOpt = userService.findByUsername(username);
            
            if (userOpt.isPresent()) {
                emailAddress.setUser(userOpt.get());
                emailAddressService.createEmailAddress(emailAddress);
                redirectAttributes.addFlashAttribute("success", "Email address added successfully!");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error adding email address: " + e.getMessage());
        }
        
        return "redirect:/profile";
    }
    
    @PostMapping("/profile/email/delete/{id}")
    public String deleteEmailAddress(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            emailAddressService.deleteEmailAddress(id);
            redirectAttributes.addFlashAttribute("success", "Email address deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error deleting email address: " + e.getMessage());
        }
        
        return "redirect:/profile";
    }
    
    @PostMapping("/profile/address/add")
    public String addAddress(@Valid @ModelAttribute("newAddress") Address address,
                           BindingResult result,
                           Authentication authentication,
                           RedirectAttributes redirectAttributes) {
        
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("addressError", "Please correct the address errors");
            return "redirect:/profile";
        }
        
        try {
            String username = authentication.getName();
            Optional<User> userOpt = userService.findByUsername(username);
            
            if (userOpt.isPresent()) {
                address.setUser(userOpt.get());
                addressService.createAddress(address);
                redirectAttributes.addFlashAttribute("success", "Address added successfully!");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error adding address: " + e.getMessage());
        }
        
        return "redirect:/profile";
    }
    
    @PostMapping("/profile/address/delete/{id}")
    public String deleteAddress(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            addressService.deleteAddress(id);
            redirectAttributes.addFlashAttribute("success", "Address deleted successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error deleting address: " + e.getMessage());
        }
        
        return "redirect:/profile";
    }
}
