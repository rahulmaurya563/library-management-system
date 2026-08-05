package com.library.management.controller;

import com.library.management.entity.Member;
import com.library.management.service.MemberService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService service;

    public MemberController(MemberService service) {
        this.service = service;
    }

    // =========================
    // ADMIN ONLY
    // =========================

    // Get All Members
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<Member> getAllMembers() {
        return service.getAllMembers();
    }

    // Get Member By ID
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public Member getMemberById(@PathVariable Long id) {
        return service.getMemberById(id);
    }

    // Add Member
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public Member addMember(@RequestBody Member member) {
        return service.saveMember(member);
    }

    // Update Member
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Member updateMember(@PathVariable Long id,
                               @RequestBody Member member) {
        return service.updateMember(id, member);
    }

    // Delete Member
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteMember(@PathVariable Long id) {
        service.deleteMember(id);
    }
}