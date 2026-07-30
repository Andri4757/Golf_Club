package com.keyin.golfclub.tournament.dto;

import com.keyin.golfclub.member.dto.MemberResponseDto;
import com.keyin.golfclub.tournament.Tournament;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record TournamentResponseDto(Long tournamentId, LocalDate startDate,
                                    LocalDate endDate, String location,
                                    BigDecimal entryFee, BigDecimal cashPrizeAmount,
                                    List<MemberResponseDto> participatingMembers) {

    public static TournamentResponseDto from(Tournament tournament) {
        List<MemberResponseDto> members = tournament.getParticipatingMembers() == null
                ? List.of()
                : tournament.getParticipatingMembers().stream()
                .map(MemberResponseDto::from)
                .toList();

        return new TournamentResponseDto(
                tournament.getTournamentId(),
                tournament.getStartDate(),
                tournament.getEndDate(),
                tournament.getLocation(),
                tournament.getEntryFee(),
                tournament.getCashPrizeAmount(),
                members
        );
    }
}
