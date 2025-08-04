package ua.foxminded.university_cms.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ua.foxminded.university_cms.service.GroupManager;
import ua.foxminded.university_cms.web.dto.GroupDto;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/groups")
public class GroupController {

    private final GroupManager groupService;

    @Autowired
    public GroupController(GroupManager groupService) {
        this.groupService = groupService;
    }

    @PostMapping
    public GroupDto create(@RequestBody GroupDto groupDto) {
        return groupService.create(groupDto);
    }

    @GetMapping("/{id}")
    public GroupDto findById(@PathVariable Long id) {
        return groupService.findById(id);
    }

    @GetMapping
    public Iterable<GroupDto> findAll() {
        return groupService.findAll();
    }

    @GetMapping("/name/{name}")
    public List<GroupDto> findByName(@PathVariable String name) {
        return groupService.findByName(name);
    }

    @PutMapping("/{id}")
    public GroupDto update(@PathVariable Long id, @RequestBody GroupDto groupDto) {
        if (!Objects.equals(groupDto.id(), id)) {
            throw new IllegalArgumentException("Invalid ID provided");
        }
        return groupService.update(id, groupDto);
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable Long id) {
        groupService.remove(id);
    }
}
