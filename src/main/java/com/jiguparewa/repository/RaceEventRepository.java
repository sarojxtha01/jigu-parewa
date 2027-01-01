package com.jiguparewa.repository;
import com.jiguparewa.model.RaceEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface RaceEventRepository extends JpaRepository<RaceEvent,Long> {
 List<RaceEvent> findAllByOrderByEventDateAsc();
}
