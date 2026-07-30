package com.keyin.golfclub.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class MemberService {

    @Autowired
    MemberRepository memberRepository;

    public Member saveMember(Member member) {
        return memberRepository.save(member);
    }

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    public Optional<Member> getMemberById(long id) {
        return memberRepository.findById(id);
    }

    public List<Member> searchMembersByName(String memberName) {
        return memberRepository.findByMemberNameContainingIgnoreCase(memberName);
    }

    public List<Member> searchMembersByMembershipType(MembershipType membershipType) {
        return memberRepository.findByMembershipType(membershipType);
    }

    public List<Member> searchMembersByPhoneNumber(String memberPhoneNumber) {
        return memberRepository.findByMemberPhoneNumberContaining(memberPhoneNumber);
    }

    public List<Member> searchMembersByTournamentStartDate(LocalDate startDate) {
        return memberRepository.findDistinctByTournamentsStartDate(startDate);
    }
}
