package rw.ac.campus.lostandfound.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rw.ac.campus.lostandfound.entity.*;
import rw.ac.campus.lostandfound.repository.*;
import java.util.List;

/**
 * LOCATION SERVICE
 * Handles saving the full Rwanda administrative hierarchy:
 * Province → District → Sector → Cell → Village
 *
 * Each level must exist before the next one can be saved.
 */
@Service
@RequiredArgsConstructor
public class LocationService {

    private final ProvinceRepository provinceRepository;
    private final DistrictRepository districtRepository;
    private final SectorRepository sectorRepository;
    private final CellRepository cellRepository;
    private final VillageRepository villageRepository;

    // ── PROVINCE ──────────────────────────────────────────────
    public Province saveProvince(Province province) {
        if (provinceRepository.existsByProvinceCode(province.getProvinceCode()))
            throw new RuntimeException("Province code already exists: " + province.getProvinceCode());
        if (provinceRepository.existsByProvinceName(province.getProvinceName()))
            throw new RuntimeException("Province name already exists: " + province.getProvinceName());
        return provinceRepository.save(province);
    }

    public List<Province> getAllProvinces() { return provinceRepository.findAll(); }

    public Province getProvinceByCode(String code) {
        return provinceRepository.findByProvinceCode(code)
                .orElseThrow(() -> new RuntimeException("Province not found: " + code));
    }

    public Province getProvinceByName(String name) {
        return provinceRepository.findByProvinceName(name)
                .orElseThrow(() -> new RuntimeException("Province not found: " + name));
    }

    // ── DISTRICT ──────────────────────────────────────────────
    public District saveDistrict(String districtName, Long provinceId) {
        Province province = provinceRepository.findById(provinceId)
                .orElseThrow(() -> new RuntimeException("Province not found: " + provinceId));
        if (districtRepository.existsByDistrictName(districtName))
            throw new RuntimeException("District already exists: " + districtName);
        District district = District.builder()
                .districtName(districtName)
                .province(province)
                .build();
        return districtRepository.save(district);
    }

    public List<District> getDistrictsByProvince(Long provinceId) {
        return districtRepository.findByProvinceId(provinceId);
    }

    // ── SECTOR ────────────────────────────────────────────────
    public Sector saveSector(String sectorName, Long districtId) {
        District district = districtRepository.findById(districtId)
                .orElseThrow(() -> new RuntimeException("District not found: " + districtId));
        Sector sector = Sector.builder()
                .sectorName(sectorName)
                .district(district)
                .build();
        return sectorRepository.save(sector);
    }

    public List<Sector> getSectorsByDistrict(Long districtId) {
        return sectorRepository.findByDistrictId(districtId);
    }

    // ── CELL ──────────────────────────────────────────────────
    public Cell saveCell(String cellName, Long sectorId) {
        Sector sector = sectorRepository.findById(sectorId)
                .orElseThrow(() -> new RuntimeException("Sector not found: " + sectorId));
        Cell cell = Cell.builder()
                .cellName(cellName)
                .sector(sector)
                .build();
        return cellRepository.save(cell);
    }

    public List<Cell> getCellsBySector(Long sectorId) {
        return cellRepository.findBySectorId(sectorId);
    }

    // ── VILLAGE ───────────────────────────────────────────────
    public Village saveVillage(String villageName, Long cellId) {
        Cell cell = cellRepository.findById(cellId)
                .orElseThrow(() -> new RuntimeException("Cell not found: " + cellId));
        Village village = Village.builder()
                .villageName(villageName)
                .cell(cell)
                .build();
        return villageRepository.save(village);
    }

    public List<Village> getVillagesByCell(Long cellId) {
        return villageRepository.findByCellId(cellId);
    }

    public Village getVillageById(Long id) {
        return villageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Village not found: " + id));
    }

    public List<Village> getAllVillages() {
        return villageRepository.findAll();
    }
}
