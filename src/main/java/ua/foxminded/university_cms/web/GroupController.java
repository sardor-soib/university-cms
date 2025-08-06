package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.foxminded.university_cms.service.GroupManager;
import ua.foxminded.university_cms.web.dto.GroupDto;

import java.util.List;
import java.util.Objects;

@Controller
public class GroupController {

    private final GroupManager groupService;

    @Autowired
    public GroupController(GroupManager groupService) {
        this.groupService = groupService;
    }

    @PostMapping("/api/groups")
    @ResponseBody
    public GroupDto create(@RequestBody GroupDto groupDto) {
        return groupService.create(groupDto);
    }

    @GetMapping("/api/groups/{id}")
    @ResponseBody
    public GroupDto findById(@PathVariable Long id) {
        return groupService.findById(id);
    }

    @GetMapping("/api/groups")
    @ResponseBody
    public Iterable<GroupDto> findAllApi() {
        return groupService.findAll();
    }

    @GetMapping("/groups")
    public String findAllWeb(Model model) {
        model.addAttribute("groups", groupService.findAll());
        return "group/Groups";
    }

    @GetMapping("/api/groups/name/{name}")
    @ResponseBody
    public List<GroupDto> findByName(@PathVariable String name) {
        return groupService.findByName(name);
    }

    @PutMapping("/api/groups/{id}")
    @ResponseBody
    public GroupDto update(@PathVariable Long id, @RequestBody GroupDto groupDto) {
        if (!Objects.equals(groupDto.id(), id)) {
            throw new IllegalArgumentException("Invalid ID provided");
        }
        return groupService.update(id, groupDto);
    }

    @DeleteMapping("/api/groups/{id}")
    @ResponseBody
    public void remove(@PathVariable Long id) {
        groupService.remove(id);
    }
}
