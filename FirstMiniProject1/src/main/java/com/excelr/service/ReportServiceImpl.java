package com.excelr.service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.excelr.entity.CitizenPlan;
import com.excelr.repository.CitizenPlanRepository;
import com.excelr.request.SearchRequest;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final CitizenPlanRepository repo;

    @Override
    public List<String> getPlanNames() {
        return repo.findAll().stream()
                .map(CitizenPlan::getPlanName)
                .filter(Objects::nonNull)
                .distinct().sorted().toList();
    }

    @Override
    public List<String> getPlanStatus() {
        return repo.findAll().stream()
                .map(CitizenPlan::getPlanStatus)
                .filter(Objects::nonNull)
                .distinct().sorted().toList();
    }

    @Override
    public List<CitizenPlan> search(SearchRequest req) {
        return repo.findAll().stream()
                .filter(p -> req.getPlanName()==null || req.getPlanName().isBlank() || req.getPlanName().equals(p.getPlanName()))
                .filter(p -> req.getPlanStatus()==null || req.getPlanStatus().isBlank() || req.getPlanStatus().equals(p.getPlanStatus()))
                .filter(p -> req.getGender()==null || req.getGender().isBlank() || req.getGender().equals(p.getGender()))
                .filter(p -> req.getStartDate()==null || (p.getPlanStartDate()!=null && !p.getPlanStartDate().isBefore(req.getStartDate())))
                .filter(p -> req.getEndDate()==null || (p.getPlanEndDate()!=null && !p.getPlanEndDate().isAfter(req.getEndDate())))
                .collect(Collectors.toList());
    }

    @Override
    public List<CitizenPlan> findAll() {
        return repo.findAll();
    }
}
