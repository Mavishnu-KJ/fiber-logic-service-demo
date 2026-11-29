package com.verizon.fiberlogic.repository;

import com.verizon.fiberlogic.model.FiberRoute;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FiberRouteRepository extends JpaRepository<FiberRoute, Long> {
    List<FiberRoute> findByRouteStatus(String status);
}
