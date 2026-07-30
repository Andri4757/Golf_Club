package com.keyin.golfclub.member;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    List<Member> findByMemberNameContainingIgnoreCase(String memberName);

    List<Member> findByMembershipType(MembershipType membershipType);

    List<Member> findByMemberPhoneNumberContaining(String memberPhoneNumber);

    List<Member> findDistinctByTournamentsStartDate(LocalDate startDate);
}
