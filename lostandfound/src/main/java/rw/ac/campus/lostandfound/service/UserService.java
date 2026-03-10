package rw.ac.campus.lostandfound.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import rw.ac.campus.lostandfound.entity.*;
import rw.ac.campus.lostandfound.repository.*;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final VillageRepository villageRepository;

    /**
     * Register a user — only village_id is required.
     * The full location chain (cell, sector, district, province)
     * is resolved automatically through the Village relationship.
     */
    public User registerUser(User user, Long villageId) {
        if (userRepository.existsByEmail(user.getEmail()))
            throw new RuntimeException("Email already registered: " + user.getEmail());

        Village village = villageRepository.findById(villageId)
                .orElseThrow(() -> new RuntimeException("Village not found: " + villageId));

        user.setVillage(village);
        return userRepository.save(user);
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found: " + id));
    }

    /**
     * PAGINATION + SORTING:
     * PageRequest.of(page, size, Sort) builds the Pageable.
     * Spring JPA translates it to SQL: ORDER BY ... LIMIT ... OFFSET ...
     */
    public Page<User> getAllUsers(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        return userRepository.findAll(PageRequest.of(page, size, sort));
    }

    // Retrieve all users from a province by CODE
    // Traversal: User → village → cell → sector → district → province.provinceCode
    public List<User> getUsersByProvinceCode(String code) {
        return userRepository.findAllByProvinceCode(code);
    }

    // Retrieve all users from a province by NAME
    public List<User> getUsersByProvinceName(String name) {
        return userRepository.findAllByProvinceName(name);
    }

    // Retrieve users by district name
    public List<User> getUsersByDistrictName(String name) {
        return userRepository.findAllByDistrictName(name);
    }

    // Retrieve users by sector name
    public List<User> getUsersBySectorName(String name) {
        return userRepository.findAllBySectorName(name);
    }

    // Paginated users by province code
    public Page<User> getUsersByProvinceCodePaged(String code, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("fullName").ascending());
        return userRepository.findAllByProvinceCodePageable(code, pageable);
    }
}
