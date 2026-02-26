package com.fitness.userservice.Controller;

import com.fitness.userservice.Dto.RegisterRequest;
import com.fitness.userservice.Dto.UserResponse;
import com.fitness.userservice.Model.User;
import com.fitness.userservice.Service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor  // constructor dependency injection no need of autowired
public class UserController {


    private UserService userService;

    @GetMapping("{userId}")
    public ResponseEntity<UserResponse> getUserProfile(@Valid @PathVariable String userId){
        return ResponseEntity.ok(userService.getUserProfile(userId));
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody RegisterRequest request){
        return ResponseEntity.ok(userService.register(request));
    }

    @GetMapping("{userId}/validate")
    public ResponseEntity<Boolean> validateUserId(@Valid @PathVariable String userId){
        return ResponseEntity.ok(userService.existByUserId(userId));
    }
}
