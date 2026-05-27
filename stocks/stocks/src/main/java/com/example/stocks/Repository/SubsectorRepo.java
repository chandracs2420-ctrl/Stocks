package com.example.stocks.Repository;

import com.example.stocks.Entity.Subsector;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubsectorRepo extends JpaRepository<Subsector, Integer> {
}