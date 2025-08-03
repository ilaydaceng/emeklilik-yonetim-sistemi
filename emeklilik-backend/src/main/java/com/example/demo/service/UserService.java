package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service // Bu sınıfın bir Spring Service bileşeni olduğunu belirtir
public class UserService {

    private final UserRepository userRepository;

    @Autowired // UserRepository'yi enjekte eder
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Tüm kullanıcıları getirir
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ID'ye göre kullanıcı getirir
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    // Kullanıcı adına göre kullanıcı getirir
    public Optional<User> getUserByKullaniciAd(String kullaniciAd) {
        return userRepository.findByKullaniciAd(kullaniciAd);
    }

    // Yeni kullanıcı kaydeder veya mevcut kullanıcıyı günceller
    public User saveUser(User user) {
        // Yeni kullanıcı kaydedilirken veya güncellenirken son giriş tarihini ayarla
        user.setSonGirisDt(LocalDateTime.now());
        return userRepository.save(user);
    }

    // Kullanıcıyı günceller
    public Optional<User> updateUser(Long id, User userDetails) {
        return userRepository.findById(id).map(existingUser -> {
            existingUser.setKullaniciAd(userDetails.getKullaniciAd());
            existingUser.setSifre(userDetails.getSifre());
            existingUser.setSonGirisDt(LocalDateTime.now()); // Güncelleme anında son giriş tarihini güncelle
            return userRepository.save(existingUser);
        });
    }

    // ID'ye göre kullanıcıyı siler
    public boolean deleteUser(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
