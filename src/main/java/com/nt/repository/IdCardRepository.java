package com.nt.repository;

import com.nt.entity.IdCard;
import com.nt.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IdCardRepository extends JpaRepository<IdCard, Integer> {
}
