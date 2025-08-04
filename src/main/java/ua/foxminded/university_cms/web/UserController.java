package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ua.foxminded.university_cms.service.UserManager;
import ua.foxminded.university_cms.web.dto.UserDto;

import java.util.Objects;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserManager<UserDto> userService;

    @Autowired
    public UserController(UserManager<UserDto> userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserDto create(@RequestBody UserDto userDto) {
        return userService.create(userDto);
    }

    @GetMapping("/{id}")
    public UserDto findById(@PathVariable Long id) {
        return userService.findById(id);
    }

    @GetMapping("/alias/{alias}")
    public UserDto findByAlias(@PathVariable String alias) {
        return userService.findByAlias(alias);
    }

    @GetMapping("/email/{email}")
    public UserDto findByEmail(@PathVariable String email) {
        return userService.findByEmail(email);
    }

    @GetMapping
    public Iterable<UserDto> findAll() {
        return userService.findAll();
    }

    @PutMapping("/{id}")
    public UserDto update(@PathVariable Long id, @RequestBody UserDto userDto)  {
        if (!Objects.equals(userDto.getId(), id)) {
            throw new IllegalArgumentException("Invalid ID provided");
        }
        return userService.update(id, userDto);
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        userService.remove(id);
    }
}
