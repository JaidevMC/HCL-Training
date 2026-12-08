
package com.library.backend.controller;

import com.library.backend.Member;
import com.library.backend.repository.MemberRepository;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/members")
@CrossOrigin(origins = "http://localhost:5173")
public class MemberController {

    private final MemberRepository memberRepository;

    public MemberController(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    // Get all members
    @GetMapping
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    // Get member by ID
    @GetMapping("/{id}")
    public Member getMemberById(@PathVariable Long id) {
        return memberRepository.findById(id).orElse(null);
    }

    // Add a new member
    @PostMapping
    public Member addMember(@RequestBody Member member) {
        return memberRepository.save(member);
    }

    // Update member
    @PutMapping("/{id}")
    public Member updateMember(@PathVariable Long id,
                               @RequestBody Member updatedMember) {

        return memberRepository.findById(id).map(member -> {

            member.setName(updatedMember.getName());
            member.setEmail(updatedMember.getEmail());
            member.setPhone(updatedMember.getPhone());
            member.setMembershipType(updatedMember.getMembershipType());
            member.setJoinDate(updatedMember.getJoinDate());

            return memberRepository.save(member);

        }).orElse(null);
    }

    // Delete member
    @DeleteMapping("/{id}")
    public String deleteMember(@PathVariable Long id) {

        memberRepository.deleteById(id);

        return "Member deleted successfully";
    }
}
