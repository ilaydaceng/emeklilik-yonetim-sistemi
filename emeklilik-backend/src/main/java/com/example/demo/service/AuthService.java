package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil; // Token üretmek için JwtUtil enjekte edildi

    // Giriş başarılıysa token döner, değilse null
    public String login(String kullaniciAd, String sifre) {
        return userRepository.findByKullaniciAd(kullaniciAd)
                .filter(user -> user.getSifre().equals(sifre))
                .map(user -> {
                    user.setSonGirisDt(LocalDateTime.now());
                    userRepository.save(user);
                    System.out.println("Son giriş tarihi güncellendi: " + user.getSonGirisDt());
                    return jwtUtil.generateToken(kullaniciAd); // Token üretildi
                }).orElse(null);
    }
}
