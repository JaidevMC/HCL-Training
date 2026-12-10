package com.library.backend.repository;

import com.library.backend.Fine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FineRepository extends JpaRepository<Fine, Long> {

    List<Fine> findByMember_Id(Long memberId);

    List<Fine> findByStatus(String status);

}