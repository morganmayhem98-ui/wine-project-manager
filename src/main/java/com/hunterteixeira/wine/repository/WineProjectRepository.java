package com.hunterteixeira.wine.repository;

import com.hunterteixeira.wine.entity.WineProject;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface WineProjectRepository extends CrudRepository<WineProject, Long> {

    @Modifying
    @Transactional
    @Query("UPDATE WineProject p SET p.status = :status WHERE p.id = :id")
    int updateStatus(@Param("id") long id, @Param("status") String status);

    @Modifying
    @Transactional
    @Query("DELETE FROM WineProject p WHERE p.id = :id")
    int deleteProjectById(@Param("id") long id);

	int deleteAllById(long id);
}
