package com.enterprise.fleet.repository;
import com.enterprise.fleet.entity.MaintenanceRecord; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List; import java.util.Optional; import org.springframework.data.jpa.repository.EntityGraph;
public interface MaintenanceRecordRepository extends JpaRepository<MaintenanceRecord,Long> { @Override @EntityGraph(attributePaths="vehicle") List<MaintenanceRecord> findAll(); @Override @EntityGraph(attributePaths="vehicle") Optional<MaintenanceRecord> findById(Long id); }
