
package com.example.traffic.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.traffic.model.Intersection;

public interface IntersectionRepository extends JpaRepository<Intersection, Long> {}
