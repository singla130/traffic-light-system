
package com.example.traffic.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.traffic.model.LightHistory;

public interface LightHistoryRepository extends JpaRepository<LightHistory, Long> {}
