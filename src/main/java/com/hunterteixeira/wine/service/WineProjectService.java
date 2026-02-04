package com.hunterteixeira.wine.service;

import com.hunterteixeira.wine.entity.WineProject;
import com.hunterteixeira.wine.repository.WineProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class WineProjectService {

    private final WineProjectRepository repository;

    public WineProjectService(WineProjectRepository repository) {
        this.repository = repository;
    }

    /**
     * List all projects (never returns null).
     */
    public Iterable<WineProject> getAllProjects() {
        return repository.findAll();
    }

    /**
     * Update ONLY the status for a project by ID.
     * Returns true if exactly 1 row was updated, false if ID was not found.
     */
    @Transactional
    public boolean updateStatus(long id, String status) {
        // Optional: normalize status input
        String cleaned = (status == null) ? null : status.trim();
        if (cleaned == null || cleaned.isBlank()) {
            return false;
        }

        int rowsUpdated = repository.updateStatus(id, cleaned);
        return rowsUpdated == 1;
    }

    /**
     * Delete a project by ID.
     * Returns true if exactly 1 row was deleted, false if ID was not found.
     * If you have ON DELETE CASCADE on child tables, they will be deleted automatically by MySQL.
     */
    @Transactional
    public boolean deleteProject(long id) {
        int rowsDeleted = repository.deleteAllById(id);
        return rowsDeleted == 1;
    }

    /**
     * Optional helper if you want to verify a single project exists.
     */
    public Optional<WineProject> getProjectById(long id) {
        return repository.findById(id);
    }

	public void updateProject(Long id, String name, String grape, Integer vintageYear, String status) {
		// TODO Auto-generated method stub
		
	}
}

