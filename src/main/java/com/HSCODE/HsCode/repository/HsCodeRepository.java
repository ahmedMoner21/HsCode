package com.HSCODE.HsCode.repository;

import com.HSCODE.HsCode.entity.HsCode;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface HsCodeRepository extends JpaRepository<HsCode, Long> {

    // find by hsCode (matches entity field name exactly)
    Optional<HsCode> findByHsCode(Double hsCode);
    boolean existsByHsCode(Double hsCode);
}
