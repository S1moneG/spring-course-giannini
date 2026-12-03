package com.tasgroup.spring_course.repository;

import com.tasgroup.spring_course.repository.model.OrdineHistory;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface OrdineHistoryMongoRepository extends MongoRepository<OrdineHistory, String> {
    Optional<List<OrdineHistory>> findByOrdineId(Long ordineId);
}
