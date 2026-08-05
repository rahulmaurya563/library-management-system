package com.library.management.service;

import com.library.management.entity.Member;
import com.library.management.exception.ResourceNotFoundException;
import com.library.management.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {

    @Autowired
    private MemberRepository memberRepository;

    // Add Member
    public Member saveMember(Member member) {
        return memberRepository.save(member);
    }

    // Get All Members
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    // Get Member By ID
    public Member getMemberById(Long id) {

        return memberRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Member not found with id : " + id));
    }

    // Update Member
    public Member updateMember(Long id, Member updatedMember) {

        Member member = memberRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Member not found with id : " + id));

        member.setName(updatedMember.getName());
        member.setEmail(updatedMember.getEmail());

        // Uncomment if your Member entity has these fields
        // member.setPhone(updatedMember.getPhone());
        // member.setAddress(updatedMember.getAddress());

        return memberRepository.save(member);
    }

    // Delete Member
    public void deleteMember(Long id) {

        if (!memberRepository.existsById(id)) {
            throw new ResourceNotFoundException("Member not found with id : " + id);
        }

        memberRepository.deleteById(id);
    }
}