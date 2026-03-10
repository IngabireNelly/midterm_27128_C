package rw.ac.campus.lostandfound.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.ac.campus.lostandfound.entity.*;
import rw.ac.campus.lostandfound.service.TagService;
import java.util.List;

@RestController
@RequestMapping("/api/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;

    @PostMapping
    public ResponseEntity<Tag> create(@RequestParam String name) {
        return ResponseEntity.ok(tagService.createTag(name));
    }

    @GetMapping
    public ResponseEntity<List<Tag>> getAll() {
        return ResponseEntity.ok(tagService.getAllTags());
    }

    @PostMapping("/{tagId}/subscribe")
    public ResponseEntity<User> subscribe(@PathVariable Long tagId, @RequestParam Long userId) {
        return ResponseEntity.ok(tagService.subscribeToTag(userId, tagId));
    }

    @DeleteMapping("/{tagId}/unsubscribe")
    public ResponseEntity<User> unsubscribe(@PathVariable Long tagId, @RequestParam Long userId) {
        return ResponseEntity.ok(tagService.unsubscribeFromTag(userId, tagId));
    }
}
