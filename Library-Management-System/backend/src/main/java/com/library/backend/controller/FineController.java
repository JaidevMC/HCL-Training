package com.library.backend.controller;

import com.library.backend.Fine;
import com.library.backend.repository.FineRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/fines")
@CrossOrigin(origins = "http://localhost:5173")
public class FineController {

    private final FineRepository fineRepository;

    public FineController(FineRepository fineRepository) {
        this.fineRepository = fineRepository;
    }

    // Get all fines
    @GetMapping
    public List<Fine> getAllFines() {
        return fineRepository.findAll();
    }

    // Get fines for a particular member
    @GetMapping("/member/{memberId}")
    public List<Fine> getFinesByMember(@PathVariable Long memberId) {
        return fineRepository.findByMember_Id(memberId);
    }

    // Get all pending fines
    @GetMapping("/pending")
    public List<Fine> getPendingFines() {
        return fineRepository.findByStatus("PENDING");
    }

    // Mark a fine as paid
    @PutMapping("/pay/{id}")
    public String payFine(@PathVariable Long id) {

        Optional<Fine> fineOptional = fineRepository.findById(id);

        if (fineOptional.isEmpty()) {
            return "Fine not found";
        }

        Fine fine = fineOptional.get();

        if (fine.getStatus().equalsIgnoreCase("PAID")) {
            return "Fine is already paid";
        }

        fine.setStatus("PAID");
        fineRepository.save(fine);

        return "Fine paid successfully";
    }
}