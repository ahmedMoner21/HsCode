package com.HSCODE.HsCode.service;

import com.HSCODE.HsCode.entity.HsCode;
import com.HSCODE.HsCode.repository.HsCodeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class HsCodeService implements HsCodeServiceInterface {

    private final HsCodeRepository repo;

    public HsCodeService(HsCodeRepository repo){
        this.repo = repo;
    }

    // Select all HsCode rows
    public List<HsCode> getAllHsCodes(){
        return repo.findAll();
    }

    // Create a new HsCode row
    public HsCode createHsCode(HsCode hsCode){
        return repo.save(hsCode);
    }

    // Find HsCode by ID
    public Optional<HsCode> findHsCodeById(Long id){
        return repo.findById(id);
    }

    // Find HsCode by code
    public Optional<HsCode> findHsCodeByCode(Double hsCode){
        return repo.findByHsCode(hsCode);
    }

//    check if the id exist to use it before update
    public boolean existsById(Long id) {
        return repo.existsById(id);
    }

    // Check if the code exist to use it in before create and insert another one
    public boolean findHsCodeByCodeExist(Double hsCode) {
        return repo.existsByHsCode(hsCode);
    }

//    Update
    public HsCode updateHsCode(Long id, HsCode updatedHsCode) {
        return repo.findById(id).map(existing -> {
            existing.setHsCode(updatedHsCode.getHsCode());
            existing.setName(updatedHsCode.getName());
            existing.setDescription(updatedHsCode.getDescription());
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("HsCode not found with id " + id));
    }

    // Delete by ID
    public void deleteHsCode(Long id){
        repo.deleteById(id);
    }
}
