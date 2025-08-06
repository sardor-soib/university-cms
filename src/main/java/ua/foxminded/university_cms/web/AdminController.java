package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.foxminded.university_cms.service.UserManager;
import ua.foxminded.university_cms.web.dto.AdminDto;

@Controller
public class AdminController {

    private final UserManager<AdminDto> adminService;

    @Autowired
    public AdminController(UserManager<AdminDto> adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/api/admins")
    @ResponseBody
    public AdminDto create(@RequestBody AdminDto adminDto) {
        return adminService.create(adminDto);
    }

    @GetMapping("/api/admins")
    @ResponseBody
    public Iterable<AdminDto> findAllApi() {
        return adminService.findAll();
    }

    @GetMapping("/admins")
    public String findAllWeb(Model model) {
        model.addAttribute("admins", adminService.findAll());
        return "admin/Admins";
    }

    @GetMapping("/api/admins/{id}")
    @ResponseBody
    public AdminDto findById(@PathVariable Long id) {
        return adminService.findById(id);
    }

    @PutMapping("/api/admins/{id}")
    @ResponseBody
    public AdminDto update(@PathVariable Long id, @RequestBody AdminDto adminDto) {
        return adminService.update(id, adminDto);
    }

    @DeleteMapping("/api/admins/{id}")
    @ResponseBody
    public void remove(@PathVariable Long id) {
        adminService.remove(id);
    }
}