package com.example.job.repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.job.entity.Skills;

public interface SkillsRepo extends JpaRepository<Skills,Long>{
	Optional<Skills> findByUserId(Long userId);
}
