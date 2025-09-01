package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.foxminded.university_cms.service.GroupManager;
import ua.foxminded.university_cms.web.dto.GroupDto;

import java.sql.SQLException;
import java.util.List;
import java.util.Objects;

@Controller
@RequestMapping("/groups")
public class GroupController {

    private static final String REDIRECT = "redirect:/groups"; //redirect after create/update/delete
    private static final String LIST = "group/list"; //groups list page
    private static final String FORM = "group/form.html"; //form.html for update/delete
    private static final String GROUPS = "groups"; //attributeName

    private final GroupManager groupService;


    @Autowired
    public GroupController(GroupManager groupService) {
        this.groupService = groupService;
    }


    @GetMapping
    public String listAllGroups(Model model) {
        model.addAttribute(GROUPS, groupService.findAll());
        return LIST;
    }

    @GetMapping("/new")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public String showCreateForm(Model model) {
        model.addAttribute("group", GroupDto.builder().build());
        return FORM;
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
        return FORM;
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
    public String searchGroups(@RequestParam(required = false) String query, Model model) throws SQLException {
        try {
            if (query == null || query.isBlank()) {
                model.addAttribute(GROUPS, groupService.findAll());
            } else if (query.matches("\\s+-\\d+")) {
                model.addAttribute(GROUPS, groupService.findByNameCriteria(query));
            } else if (query.matches("\\d+")) {
                model.addAttribute(GROUPS, groupService.findByStudentCount(Integer.parseInt(query)));
            } else
                model.addAttribute(GROUPS, List.of());
            return LIST;
        }catch (SQLException e){
            throw new SQLException("Error during search operation", e);
        }
    }
}
