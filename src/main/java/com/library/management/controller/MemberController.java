package com.library.management.controller;

import com.library.management.entity.Member;
import com.library.management.service.MemberService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService service;

    public MemberController(MemberService service) {
        this.service = service;
    }

    // Get All Members
    @GetMapping
    public List<Member> getAllMembers() {
        return service.getAllMembers();
    }

    // Get Member By ID
    @GetMapping("/{id}")
    public Member getMemberById(@PathVariable Long id) {
        return service.getMemberById(id);
    }

    // Add Member
    @PostMapping
    public Member addMember(@RequestBody Member member) {
        return service.saveMember(member);
    }

    // Update Member
    @PutMapping("/{id}")
    public Member updateMember(@PathVariable Long id,
                               @RequestBody Member member) {
        return service.updateMember(id, member);
    }

    // Delete Member
    @DeleteMapping("/{id}")
    public void deleteMember(@PathVariable Long id) {
        service.deleteMember(id);
    }
}