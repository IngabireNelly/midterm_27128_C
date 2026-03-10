package rw.ac.campus.lostandfound.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rw.ac.campus.lostandfound.entity.*;
import rw.ac.campus.lostandfound.repository.*;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TagService {

    private final TagRepository tagRepository;
    private final UserRepository userRepository;

    public Tag createTag(String name) {
        if (tagRepository.existsByName(name))
            throw new RuntimeException("Tag already exists: " + name);
        return tagRepository.save(Tag.builder().name(name).build());
    }

    public List<Tag> getAllTags() { return tagRepository.findAll(); }

    /**
     * MANY-TO-MANY: Subscribe user to tag.
     * Adds a row in user_tags join table (user_id, tag_id).
     */
    public User subscribeToTag(Long userId, Long tagId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Tag tag = tagRepository.findById(tagId)
                .orElseThrow(() -> new RuntimeException("Tag not found"));
        if (!user.getSubscribedTags().contains(tag))
            user.getSubscribedTags().add(tag);
        return userRepository.save(user);
    }

    public User unsubscribeFromTag(Long userId, Long tagId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Tag tag = tagRepository.findById(tagId)
                .orElseThrow(() -> new RuntimeException("Tag not found"));
        user.getSubscribedTags().remove(tag);
        return userRepository.save(user);
    }
}
