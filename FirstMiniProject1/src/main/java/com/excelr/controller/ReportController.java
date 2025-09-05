package com.excelr.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.excelr.entity.CitizenPlan;
import com.excelr.request.SearchRequest;
import com.excelr.service.ReportService;
import com.excelr.util.ExcelGenerator;
import com.excelr.util.PdfGenerator;

import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ReportController {

    private final ReportService service;

    @GetMapping("/")
    public String loadIndex(Model model) {
        model.addAttribute("search", new SearchRequest());
        model.addAttribute("names", service.getPlanNames());
        model.addAttribute("status", service.getPlanStatus());
        model.addAttribute("plans", service.findAll());
        return "index";
    }

    @PostMapping("/searchData")
    public String search(@ModelAttribute("search") SearchRequest req, Model model) {
        List<CitizenPlan> plans = service.search(req);
        model.addAttribute("plans", plans);
        model.addAttribute("names", service.getPlanNames());
        model.addAttribute("status", service.getPlanStatus());
        return "index";
    }

    @GetMapping("/excel")
    public void exportExcel(HttpServletResponse response) throws Exception {
        response.setContentType("application/octet-stream");
        response.setHeader("Content-Disposition", "attachment; filename=plans.xlsx");
        new ExcelGenerator().write(service.findAll(), response.getOutputStream());
    }

    @GetMapping("/pdf")
    public void exportPdf(HttpServletResponse response) throws Exception {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=plans.pdf");
        new PdfGenerator().write(service.findAll(), response.getOutputStream());
    }
}
