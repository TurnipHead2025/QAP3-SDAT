package com.sheri.golf_club_api.tournaments;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sheri.golf_club_api.member.Member;
import com.sheri.golf_club_api.member.MemberRepository;

@Service
public class TournamentService {
    private final TournamentRepository tournamentRepository;
    private final MemberRepository memberRepository;

    public TournamentService(TournamentRepository tournamentRepository, MemberRepository memberRepository) {
        this.tournamentRepository = tournamentRepository;
        this.memberRepository = memberRepository;
    }

    public Tournament addTournament(Tournament tournament) {
        return tournamentRepository.save(tournament);
    }

    public List<Tournament> getAllTournaments() {
        return tournamentRepository.findAll();
    }

    public Optional<Tournament> getTournamentById(Long id) {
        return tournamentRepository.findById(id);
    }

    public List<Tournament> searchByStartDate(LocalDate startDate) {
        return tournamentRepository.findByStartDate(startDate);
    }

    public List<Tournament> searchByLocation(String location) {
        return tournamentRepository.findByLocationContainingIgnoreCase(location);
    }

    @Transactional
    public Optional<Tournament> registerMember(Long tournamentId, Long memberId) {
        Optional<Tournament> tournamentResult = tournamentRepository.findById(tournamentId);
        Optional<Member> memberResult = memberRepository.findById(memberId);

        if (tournamentResult.isEmpty() || memberResult.isEmpty()) {
            return Optional.empty();
        }

        Tournament tournament = tournamentResult.get();
        Member member = memberResult.get();

        boolean alreadyRegistered = tournament.getParticipatingMembers().stream()
                .anyMatch(existingMember -> existingMember.getMemberId().equals(member.getMemberId()));

        if (!alreadyRegistered) {
            tournament.getParticipatingMembers().add(member);
        }

        return Optional.of(tournamentRepository.save(tournament));
    }
}