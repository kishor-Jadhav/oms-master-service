package com.hotel.master_service.Controllers;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class WelcomeController {
    @GetMapping("/welcome")
    public String getMethodName() {
        return  "welcome order";
    }
    
}
