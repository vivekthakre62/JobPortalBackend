package com.example.job.repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.job.entity.Languages;

public interface LanguageRepo extends JpaRepository<Languages, Long> {
	Optional<Languages> findByUserId(Long id);
}
