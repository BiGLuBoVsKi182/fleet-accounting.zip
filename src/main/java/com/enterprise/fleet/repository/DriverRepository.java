package com.enterprise.fleet.repository;
import com.enterprise.fleet.entity.Driver; import org.springframework.data.jpa.repository.JpaRepository; 
public interface DriverRepository extends JpaRepository<Driver,Long> {  }
