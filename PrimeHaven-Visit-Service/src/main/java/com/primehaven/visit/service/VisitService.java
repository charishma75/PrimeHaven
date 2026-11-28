package com.primehaven.visit.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.primehaven.visit.entity.Visit;
import com.primehaven.visit.repository.VisitRepository;

@Service
public class VisitService {

    private final VisitRepository visitRepository;

    public VisitService(VisitRepository visitRepository) {
        this.visitRepository = visitRepository;
    }

    public List<Visit> getAllVisits() {
        return visitRepository.findAll();
    }

    public Optional<Visit> getVisitById(Long id) {
        return visitRepository.findById(id);
    }

    public List<Visit> getVisitsByUserId(Long userId) {
        return visitRepository.findByUserId(userId);
    }

    public List<Visit> getVisitsByPropertyId(Long propertyId) {
        return visitRepository.findByPropertyId(propertyId);
    }

    public Visit scheduleVisit(Visit visit) {
        if (visit.getVisitDate() == null) {
            visit.setVisitDate(LocalDateTime.now().plusDays(1));
        }
        return visitRepository.save(visit);
    }
}
