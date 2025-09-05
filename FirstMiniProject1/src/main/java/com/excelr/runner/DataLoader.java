package com.excelr.runner;

import java.time.LocalDate;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.excelr.entity.CitizenPlan;
import com.excelr.repository.CitizenPlanRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final CitizenPlanRepository repo;

    @Override
    public void run(String... args) {
        if (repo.count() > 0) return;

        CitizenPlan p1 = plan("Ramesh","Male","Cash","Approved",
                LocalDate.now().minusMonths(2), LocalDate.now().plusMonths(10), 6500.0);

        CitizenPlan p2 = plan("Sita","Fe-Male","Food","Denied",
                null,null,null);

        CitizenPlan p3 = plan("Anil","Male","Medical","Terminated",
                LocalDate.now().minusMonths(8), LocalDate.now().minusMonths(1), null);

        CitizenPlan p4 = plan("Priya","Fe-Male","Employment","Approved",
                LocalDate.now().minusMonths(1), LocalDate.now().plusMonths(5), 12000.0);

        repo.saveAll(List.of(p1,p2,p3,p4));
    }

    private CitizenPlan plan(String name,String gender,String pname,String pstatus,
                             LocalDate s, LocalDate e, Double amt){
        CitizenPlan p = new CitizenPlan();
        p.setCitizenName(name);
        p.setGender(gender);
        p.setPlanName(pname);
        p.setPlanStatus(pstatus);
        p.setPlanStartDate(s);
        p.setPlanEndDate(e);
        p.setBenefitAmt(amt);
        return p;
    }
}
