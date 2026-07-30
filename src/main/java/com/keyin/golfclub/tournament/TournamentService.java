package com.keyin.golfclub.tournament;

import com.keyin.golfclub.member.Member;
import com.keyin.golfclub.member.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class TournamentService {

    @Autowired
    TournamentRepository tournamentRepository;

    @Autowired
    MemberRepository memberRepository;

    public Tournament saveTournament(Tournament tournament) {
        return tournamentRepository.save(tournament);
    }

    public List<Tournament> getAllTournaments() {
        return tournamentRepository.findAll();
    }

    public Optional<Tournament> getTournamentById(long id) {
        return tournamentRepository.findById(id);
    }

    public List<Tournament> searchTournamentsByStartDate(LocalDate startDate) {
        return tournamentRepository.findByStartDate(startDate);
    }

    public List<Tournament> searchTournamentsByLocation(String location) {
        return tournamentRepository.findByLocationContainingIgnoreCase(location);
    }

    public String addMemberToTournament(Long tournamentId, Long memberId) {
        Optional<Tournament> foundTournament = tournamentRepository.findById(tournamentId);
        Optional<Member> foundMember = memberRepository.findById(memberId);

        if (foundTournament.isPresent() && foundMember.isPresent()) {
            Tournament tournament = foundTournament.get();
            Member member = foundMember.get();

            if (!tournament.getParticipatingMembers().contains(member)) {
                tournament.getParticipatingMembers().add(member);
                tournamentRepository.save(tournament);
            }

            return "Member " + member.getMemberName()
                    + " has been added to tournament " + tournament.getTournamentId();
        } else {
            return "Tournament or Member not found";
        }
    }
}
