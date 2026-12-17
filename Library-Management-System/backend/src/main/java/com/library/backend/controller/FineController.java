
package com.library.backend.controller;

import com.library.backend.Fine;
import com.library.backend.Member;
import com.library.backend.repository.FineRepository;
import com.library.backend.repository.MemberRepository;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/fines")
@CrossOrigin(origins = "http://localhost:5173")
public class FineController {

    private final FineRepository fineRepository;
    private final MemberRepository memberRepository;

    public FineController(
            FineRepository fineRepository,
            MemberRepository memberRepository) {

        this.fineRepository = fineRepository;
        this.memberRepository = memberRepository;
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

    // Get fines belonging to the logged-in student
    @GetMapping("/my-fines")
    public ResponseEntity<?> getMyFines(Principal principal) {

        Optional<Member> member =
                memberRepository.findByEmail(principal.getName());

        if (member.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        List<Fine> fines =
                fineRepository.findByMember_Id(member.get().getId());

        return ResponseEntity.ok(fines);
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
