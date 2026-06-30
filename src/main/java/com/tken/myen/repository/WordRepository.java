package com.tken.myen.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tken.myen.entity.Word;

@Repository
public interface WordRepository extends JpaRepository<Word, UUID> {

}
