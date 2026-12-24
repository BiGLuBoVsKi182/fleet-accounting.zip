package com.enterprise.fleet.repository;
import com.enterprise.fleet.entity.Trip; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List; import java.util.Optional; import org.springframework.data.jpa.repository.EntityGraph;
public interface TripRepository extends JpaRepository<Trip,Long> { @Override @EntityGraph(attributePaths={"vehicle","driver"}) List<Trip> findAll(); @Override @EntityGraph(attributePaths={"vehicle","driver"}) Optional<Trip> findById(Long id); }
