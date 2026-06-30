package com.tken.myen.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tken.myen.entity.Example;

@Repository
public interface ExampleRepository extends JpaRepository<Example, UUID> {

    
    
}
