package rw.ac.campus.lostandfound.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.ac.campus.lostandfound.entity.*;
import rw.ac.campus.lostandfound.service.LocationService;
import java.util.List;

/**
 * LOCATION CONTROLLER
 * Exposes APIs to save Rwanda's full administrative hierarchy:
 * Province → District → Sector → Cell → Village
 */
@RestController
@RequestMapping("/api/location")
@RequiredArgsConstructor
public class LocationController {

    private final LocationService locationService;

    // ── PROVINCE ──────────────────────────────────────────────

    @PostMapping("/provinces")
    public ResponseEntity<Province> createProvince(@RequestBody Province province) {
        return ResponseEntity.ok(locationService.saveProvince(province));
    }

    @GetMapping("/provinces")
    public ResponseEntity<List<Province>> getAllProvinces() {
        return ResponseEntity.ok(locationService.getAllProvinces());
    }

    @GetMapping("/provinces/code/{code}")
    public ResponseEntity<Province> getProvinceByCode(@PathVariable String code) {
        return ResponseEntity.ok(locationService.getProvinceByCode(code));
    }

    @GetMapping("/provinces/name/{name}")
    public ResponseEntity<Province> getProvinceByName(@PathVariable String name) {
        return ResponseEntity.ok(locationService.getProvinceByName(name));
    }

    // ── DISTRICT ──────────────────────────────────────────────

    // POST /api/location/districts?districtName=Gasabo&provinceId=1
    @PostMapping("/districts")
    public ResponseEntity<District> createDistrict(@RequestParam String districtName,
                                                    @RequestParam Long provinceId) {
        return ResponseEntity.ok(locationService.saveDistrict(districtName, provinceId));
    }

    @GetMapping("/districts/province/{provinceId}")
    public ResponseEntity<List<District>> getDistrictsByProvince(@PathVariable Long provinceId) {
        return ResponseEntity.ok(locationService.getDistrictsByProvince(provinceId));
    }

    // ── SECTOR ────────────────────────────────────────────────

    @PostMapping("/sectors")
    public ResponseEntity<Sector> createSector(@RequestParam String sectorName,
                                                @RequestParam Long districtId) {
        return ResponseEntity.ok(locationService.saveSector(sectorName, districtId));
    }

    @GetMapping("/sectors/district/{districtId}")
    public ResponseEntity<List<Sector>> getSectorsByDistrict(@PathVariable Long districtId) {
        return ResponseEntity.ok(locationService.getSectorsByDistrict(districtId));
    }

    // ── CELL ──────────────────────────────────────────────────

    @PostMapping("/cells")
    public ResponseEntity<Cell> createCell(@RequestParam String cellName,
                                            @RequestParam Long sectorId) {
        return ResponseEntity.ok(locationService.saveCell(cellName, sectorId));
    }

    @GetMapping("/cells/sector/{sectorId}")
    public ResponseEntity<List<Cell>> getCellsBySector(@PathVariable Long sectorId) {
        return ResponseEntity.ok(locationService.getCellsBySector(sectorId));
    }

    // ── VILLAGE ───────────────────────────────────────────────

    @PostMapping("/villages")
    public ResponseEntity<Village> createVillage(@RequestParam String villageName,
                                                  @RequestParam Long cellId) {
        return ResponseEntity.ok(locationService.saveVillage(villageName, cellId));
    }

    @GetMapping("/villages/cell/{cellId}")
    public ResponseEntity<List<Village>> getVillagesByCell(@PathVariable Long cellId) {
        return ResponseEntity.ok(locationService.getVillagesByCell(cellId));
    }

    @GetMapping("/villages")
    public ResponseEntity<List<Village>> getAllVillages() {
        return ResponseEntity.ok(locationService.getAllVillages());
    }
}
