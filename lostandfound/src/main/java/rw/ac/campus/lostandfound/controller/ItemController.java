package rw.ac.campus.lostandfound.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.ac.campus.lostandfound.entity.Item;
import rw.ac.campus.lostandfound.service.ItemService;
import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @PostMapping
    public ResponseEntity<Item> report(@RequestBody Item item,
                                        @RequestParam Long userId,
                                        @RequestParam(required = false) List<Long> tagIds) {
        return ResponseEntity.ok(itemService.reportItem(item, userId, tagIds));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Item> getById(@PathVariable Long id) {
        return ResponseEntity.ok(itemService.getItemById(id));
    }

    @GetMapping
    public ResponseEntity<Page<Item>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "reportedAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {
        return ResponseEntity.ok(itemService.getAllItems(page, size, sortBy, direction));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Page<Item>> getByStatus(
            @PathVariable String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "reportedAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {
        return ResponseEntity.ok(itemService.getItemsByStatus(status, page, size, sortBy, direction));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<Item>> search(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(itemService.searchItems(keyword, page, size));
    }

    @PatchMapping("/{id}/resolve")
    public ResponseEntity<Item> resolve(@PathVariable Long id) {
        return ResponseEntity.ok(itemService.markAsResolved(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Item>> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(itemService.getItemsByUser(userId));
    }
}
