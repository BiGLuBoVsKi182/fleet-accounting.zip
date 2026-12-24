package com.enterprise.fleet.repository;
import com.enterprise.fleet.entity.Vehicle; import org.springframework.data.jpa.repository.JpaRepository; 
public interface VehicleRepository extends JpaRepository<Vehicle,Long> {  }
