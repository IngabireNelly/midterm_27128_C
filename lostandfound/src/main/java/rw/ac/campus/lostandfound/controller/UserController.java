package rw.ac.campus.lostandfound.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.ac.campus.lostandfound.entity.User;
import rw.ac.campus.lostandfound.service.UserService;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * POST /api/users?villageId=5
     * User is registered with ONLY a villageId.
     * Province, District, Sector, Cell are all resolved automatically.
     */
    @PostMapping
    public ResponseEntity<User> register(@RequestBody User user,
                                          @RequestParam Long villageId) {
        return ResponseEntity.ok(userService.registerUser(user, villageId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    // GET /api/users?page=0&size=10&sortBy=fullName&direction=asc
    @GetMapping
    public ResponseEntity<Page<User>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "fullName") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        return ResponseEntity.ok(userService.getAllUsers(page, size, sortBy, direction));
    }

    // GET /api/users/province/code/KG
    @GetMapping("/province/code/{code}")
    public ResponseEntity<List<User>> getByProvinceCode(@PathVariable String code) {
        return ResponseEntity.ok(userService.getUsersByProvinceCode(code));
    }

    // GET /api/users/province/name/Kigali City
    @GetMapping("/province/name/{name}")
    public ResponseEntity<List<User>> getByProvinceName(@PathVariable String name) {
        return ResponseEntity.ok(userService.getUsersByProvinceName(name));
    }

    // GET /api/users/district/Gasabo
    @GetMapping("/district/{name}")
    public ResponseEntity<List<User>> getByDistrict(@PathVariable String name) {
        return ResponseEntity.ok(userService.getUsersByDistrictName(name));
    }

    // GET /api/users/sector/Remera
    @GetMapping("/sector/{name}")
    public ResponseEntity<List<User>> getBySector(@PathVariable String name) {
        return ResponseEntity.ok(userService.getUsersBySectorName(name));
    }

    // GET /api/users/province/code/KG/paged?page=0&size=5
    @GetMapping("/province/code/{code}/paged")
    public ResponseEntity<Page<User>> getByProvinceCodePaged(
            @PathVariable String code,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(userService.getUsersByProvinceCodePaged(code, page, size));
    }
}
