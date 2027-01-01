package com.jiguparewa.repository;
import com.jiguparewa.model.Pigeon;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PigeonRepository extends JpaRepository<Pigeon,Long>{ List<Pigeon> findByOwnerEmailOrderByIdDesc(String email); }
