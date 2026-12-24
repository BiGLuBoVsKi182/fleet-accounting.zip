package com.enterprise.fleet.repository;
import com.enterprise.fleet.entity.FuelRecord; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List; import java.util.Optional; import org.springframework.data.jpa.repository.EntityGraph;
public interface FuelRecordRepository extends JpaRepository<FuelRecord,Long> { @Override @EntityGraph(attributePaths="vehicle") List<FuelRecord> findAll(); @Override @EntityGraph(attributePaths="vehicle") Optional<FuelRecord> findById(Long id); }
