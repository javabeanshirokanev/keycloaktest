package com.med.keycloaktest;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@CrossOrigin
@RestController
public class TestController {
    @PostMapping("/action")
    public String act(Principal principal) {
        return "This is action!";
    }
}
