/**
 * 
 */
package com.cj.controller;

import java.util.Map;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @GetMapping("/me")
    public Map<String, Object> getCurrentUser(
            @AuthenticationPrincipal OAuth2User oauth2User) {

        if (oauth2User == null) {
            return Map.of("authenticated", false);
        }

        return Map.of(
            "authenticated", true,
            "email", oauth2User.getAttribute("email"),
            "name", oauth2User.getAttribute("name")
        );
    }
}

