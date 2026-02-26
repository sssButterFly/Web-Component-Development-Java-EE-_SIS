package org.example.sis;

import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
public class UserController {

    @PostMapping("/test")
    public String test(@Valid @RequestBody UserRequest user) {
        return "Validation passed!";
    }
}