package rw.ac.campus.lostandfound.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.ac.campus.lostandfound.entity.UserProfile;
import rw.ac.campus.lostandfound.service.UserProfileService;

@RestController
@RequestMapping("/api/profiles")
@RequiredArgsConstructor
public class UserProfileController {

    private final UserProfileService userProfileService;

    @PostMapping
    public ResponseEntity<UserProfile> create(@RequestBody UserProfile profile,
                                               @RequestParam Long userId) {
        return ResponseEntity.ok(userProfileService.createProfile(userId, profile));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<UserProfile> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(userProfileService.getByUserId(userId));
    }

    @PutMapping("/user/{userId}")
    public ResponseEntity<UserProfile> update(@PathVariable Long userId,
                                               @RequestBody UserProfile profile) {
        return ResponseEntity.ok(userProfileService.updateProfile(userId, profile));
    }
}
