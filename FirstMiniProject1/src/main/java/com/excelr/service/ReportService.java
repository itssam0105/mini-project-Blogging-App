package com.excelr.service;

import java.util.List;
import com.excelr.entity.CitizenPlan;
import com.excelr.request.SearchRequest;

public interface ReportService {
    List<String> getPlanNames();
    List<String> getPlanStatus();
    List<CitizenPlan> search(SearchRequest req);
    List<CitizenPlan> findAll();
}
