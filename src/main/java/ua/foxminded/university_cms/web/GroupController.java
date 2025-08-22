package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.foxminded.university_cms.service.GroupManager;
import ua.foxminded.university_cms.web.dto.GroupDto;

import java.util.List;
import java.util.Objects;

@Controller
@RequestMapping("/groups")
public class GroupController {

    private static final String REDIRECT = "redirect:/groups";
    private final GroupManager groupService;


    @Autowired
    public GroupController(GroupManager groupService) {
        this.groupService = groupService;
    }


    @GetMapping
    public String listAllGroups(Model model) {
        model.addAttribute("groups", groupService.findAll());
        return "group/list";
    }

    @GetMapping("/new")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String showCreateForm(Model model) {
        model.addAttribute("group", GroupDto.builder().build());
        return "group/form";
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String addGroup(@ModelAttribute GroupDto groupDto) {
        groupService.create(groupDto);
        return REDIRECT;
    }

    @GetMapping("/{id}/edit")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("group", groupService.findById(id));
        return "group/form";
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String update(@PathVariable Long id, @ModelAttribute GroupDto groupDto) {
        if (!Objects.equals(groupDto.id(), id)) {
            throw new IllegalArgumentException("Invalid ID provided");
        }
        groupService.update(id, groupDto);
        return REDIRECT;
    }

    @PostMapping("/{id}/delete")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String delete(@PathVariable Long id) {
        groupService.remove(id);
        return REDIRECT;
    }

    @GetMapping("/search")
    public String searchGroups(@RequestParam(required = false) String query, Model model) {
        if (query == null || query.isBlank()) {
            model.addAttribute("groups", groupService.findAll());
        } else if (query.matches("\\s+-\\d+")) {
            model.addAttribute("groups", groupService.findByNameCriteria(query));
        } else if (query.matches("\\d+")) {
            model.addAttribute("groups", groupService.findByStudentCount(Integer.parseInt(query)));
        } else
            model.addAttribute("groups", List.of());
        return "group/list";
    }
}
