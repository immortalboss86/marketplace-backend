package com.example.marketplace.controller;


import com.example.marketplace.dto.UserCreateRequestDto;
import com.example.marketplace.dto.UserResponseDto;
import com.example.marketplace.dto.UserUpdateRequestDto;
import com.example.marketplace.entity.User;
import com.example.marketplace.service.UserService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserResponseDto register(@Valid @RequestBody UserCreateRequestDto request) {
        User user = userService.register(
                request.getEmail(),
                request.getName()
        );

        return new UserResponseDto(
                user.getId(),
                user.getEmail(),
                user.getName()
        );
    }

    @GetMapping("/{id}")
    public UserResponseDto getById(@PathVariable Long id) {

        User user = userService.getById(id);

        return new UserResponseDto(
                user.getId(),
                user.getEmail(),
                user.getName()
        );
    }

    @GetMapping
    public Page<UserResponseDto> getAll(Pageable pageable) {
        return userService.getAll(pageable)
                .map(user -> new UserResponseDto(
                        user.getId(),
                        user.getEmail(),
                        user.getName()
                ));
    }

    @PutMapping("/{id}")
    public UserResponseDto update(@PathVariable Long id,
                                  @Valid @RequestBody UserUpdateRequestDto request) {
        User user = userService.update(id,
                request.getEmail(),
                request.getName());

        return new UserResponseDto(
                user.getId(),
                user.getEmail(),
                user.getName()
        );
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        userService.deleteById(id);
    }
}
