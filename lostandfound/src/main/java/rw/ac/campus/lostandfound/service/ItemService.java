package rw.ac.campus.lostandfound.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import rw.ac.campus.lostandfound.entity.*;
import rw.ac.campus.lostandfound.repository.*;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;
    private final UserRepository userRepository;
    private final TagRepository tagRepository;

    public Item reportItem(Item item, Long userId, List<Long> tagIds) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));

        if (itemRepository.existsByTitleAndReportedById(item.getTitle(), userId))
            throw new RuntimeException("You already reported an item with this title");

        item.setReportedBy(user);
        item.setReportedAt(LocalDateTime.now());
        item.setResolved(false);

        if (tagIds != null && !tagIds.isEmpty())
            item.setTags(tagRepository.findAllById(tagIds));

        return itemRepository.save(item);
    }

    public Item getItemById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found: " + id));
    }

    public Page<Item> getAllItems(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        return itemRepository.findAll(PageRequest.of(page, size, sort));
    }

    public Page<Item> getItemsByStatus(String status, int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        return itemRepository.findByStatus(status.toUpperCase(), PageRequest.of(page, size, sort));
    }

    public Page<Item> searchItems(String keyword, int page, int size) {
        return itemRepository.searchByKeyword(keyword,
                PageRequest.of(page, size, Sort.by("reportedAt").descending()));
    }

    public Item markAsResolved(Long id) {
        Item item = getItemById(id);
        item.setResolved(true);
        return itemRepository.save(item);
    }

    public List<Item> getItemsByUser(Long userId) {
        return itemRepository.findByReportedById(userId);
    }
}
