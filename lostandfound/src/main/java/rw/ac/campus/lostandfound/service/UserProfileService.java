package rw.ac.campus.lostandfound.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rw.ac.campus.lostandfound.entity.*;
import rw.ac.campus.lostandfound.repository.*;

@Service
@RequiredArgsConstructor
public class UserProfileService {

    private final UserProfileRepository userProfileRepository;
    private final UserRepository userRepository;

    /**
     * ONE-TO-ONE: Create a profile for a user.
     * existsBy ensures each user can only have one profile.
     */
    public UserProfile createProfile(Long userId, UserProfile profile) {
        if (userProfileRepository.existsByUserId(userId))
            throw new RuntimeException("Profile already exists for user: " + userId);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));
        profile.setUser(user);
        return userProfileRepository.save(profile);
    }

    public UserProfile getByUserId(Long userId) {
        return userProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Profile not found for user: " + userId));
    }

    public UserProfile updateProfile(Long userId, UserProfile updated) {
        UserProfile existing = getByUserId(userId);
        existing.setCampusName(updated.getCampusName());
        existing.setStudentId(updated.getStudentId());
        existing.setBio(updated.getBio());
        existing.setProfilePictureUrl(updated.getProfilePictureUrl());
        return userProfileRepository.save(existing);
    }
}
