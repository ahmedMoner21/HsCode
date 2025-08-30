package com.HSCODE.HsCode.service;

import com.HSCODE.HsCode.entity.HsCode;

import java.util.List;
import java.util.Optional;

public interface HsCodeServiceInterface {
    public List<HsCode> getAllHsCodes();
    public HsCode createHsCode(HsCode hsCode);
    public Optional<HsCode> findHsCodeById(Long id);
    public Optional<HsCode> findHsCodeByCode(Double hsCode);
    public boolean existsById(Long id);
    public boolean findHsCodeByCodeExist(Double hsCode);
    public HsCode updateHsCode(Long id, HsCode updatedHsCode);
    public void deleteHsCode(Long id);
}
