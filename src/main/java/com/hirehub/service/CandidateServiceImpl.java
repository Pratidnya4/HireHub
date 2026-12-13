
package com.hirehub.service;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import com.hirehub.dto.CandidateRequestDTO;
import com.hirehub.dto.CandidateResponseDTO;
import com.hirehub.entity.Candidate;
import com.hirehub.entity.User;
import com.hirehub.exception.DuplicateResourceException;
import com.hirehub.exception.ResourceNotFoundException;
import com.hirehub.repository.CandidateRepository;
import com.hirehub.repository.UserRepository;

@Service
public class CandidateServiceImpl implements CandidateService {

    private final CandidateRepository candidateRepository;
    private final UserRepository userRepository;

    public CandidateServiceImpl(
            CandidateRepository candidateRepository,
            UserRepository userRepository) {
        this.candidateRepository = candidateRepository;
        this.userRepository = userRepository;
    }

    @Override
    public CandidateResponseDTO createCandidateProfile(
            Long userId,
            Long loggedInUserId,
            boolean isAdmin,
            CandidateRequestDTO dto) {

        if (!isAdmin && !userId.equals(loggedInUserId)) {
            throw new AccessDeniedException(
                    "You can create a profile only for yourself");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + userId));

        if (candidateRepository.existsByUserId(userId)) {
            throw new DuplicateResourceException(
                    "Candidate profile already exists for this user!");
        }

        Candidate candidate = new Candidate();
        candidate.setUser(user);
        candidate.setPhone(dto.getPhone());
        candidate.setLocation(dto.getLocation());
        candidate.setSkills(dto.getSkills());
        candidate.setExperience(dto.getExperience());
        candidate.setEducation(dto.getEducation());
        candidate.setBio(dto.getBio());

        Candidate savedCandidate = candidateRepository.save(candidate);

        return convertToResponseDTO(savedCandidate);
    }

    @Override
    public CandidateResponseDTO getCandidateProfile(
            Long candidateId,
            Long loggedInUserId,
            boolean isAdmin) {

        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Candidate not found with id: " + candidateId));

        if (!isAdmin &&
                !candidate.getUser().getId().equals(loggedInUserId)) {
            throw new AccessDeniedException(
                    "You cannot view another candidate's profile");
        }

        return convertToResponseDTO(candidate);
    }

    @Override
    public CandidateResponseDTO updateCandidateProfile(
            Long candidateId,
            Long loggedInUserId,
            boolean isAdmin,
            CandidateRequestDTO dto) {

        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Candidate not found with id: " + candidateId));

        if (!isAdmin &&
                !candidate.getUser().getId().equals(loggedInUserId)) {
            throw new AccessDeniedException(
                    "You cannot update another candidate's profile");
        }

        candidate.setPhone(dto.getPhone());
        candidate.setLocation(dto.getLocation());
        candidate.setSkills(dto.getSkills());
        candidate.setExperience(dto.getExperience());
        candidate.setEducation(dto.getEducation());
        candidate.setBio(dto.getBio());

        Candidate updatedCandidate = candidateRepository.save(candidate);

        return convertToResponseDTO(updatedCandidate);
    }

    private CandidateResponseDTO convertToResponseDTO(Candidate candidate) {

        User user = candidate.getUser();

        return new CandidateResponseDTO(
                candidate.getId(),
                user.getId(),
                user.getName(),
                user.getEmail(),
                candidate.getPhone(),
                candidate.getLocation(),
                candidate.getSkills(),
                candidate.getExperience(),
                candidate.getEducation(),
                candidate.getBio());
    }
}
