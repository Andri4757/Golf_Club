package com.keyin.golfclub.member.dto;

import com.keyin.golfclub.member.Member;
import com.keyin.golfclub.member.MembershipType;

import java.time.LocalDate;

public record MemberResponseDto(Long memberId, String memberName, String memberAddress,
                                String memberEmailAddress, String memberPhoneNumber,
                                LocalDate membershipStartDate,
                                MembershipType membershipType) {

    public static MemberResponseDto from(Member member) {
        return new MemberResponseDto(
                member.getMemberId(),
                member.getMemberName(),
                member.getMemberAddress(),
                member.getMemberEmailAddress(),
                member.getMemberPhoneNumber(),
                member.getMembershipStartDate(),
                member.getMembershipType()
        );
    }
}
