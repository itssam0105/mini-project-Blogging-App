package com.excelr.util;

import java.io.OutputStream;
import java.util.List;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.excelr.entity.CitizenPlan;

public class ExcelGenerator {

    public void write(List<CitizenPlan> data, OutputStream os) throws Exception {
        try (Workbook wb = new XSSFWorkbook()) {
            Sheet sh = wb.createSheet("Plans");
            int r = 0;

            // header
            Row header = sh.createRow(r++);
            String[] cols = {"Id","Holder","Gender","Plan Name","Plan Status","Start Date","End Date","Benefit Amt"};
            for (int i=0;i<cols.length;i++) header.createCell(i).setCellValue(cols[i]);

            // rows
            for (CitizenPlan p : data) {
                Row row = sh.createRow(r++);
                int c = 0;
                row.createCell(c++).setCellValue(p.getId()==null?0:p.getId());
                row.createCell(c++).setCellValue(n(p.getCitizenName()));
                row.createCell(c++).setCellValue(n(p.getGender()));
                row.createCell(c++).setCellValue(n(p.getPlanName()));
                row.createCell(c++).setCellValue(n(p.getPlanStatus()));
                row.createCell(c++).setCellValue(p.getPlanStartDate()==null? "" : p.getPlanStartDate().toString());
                row.createCell(c++).setCellValue(p.getPlanEndDate()==null? "" : p.getPlanEndDate().toString());
                row.createCell(c++).setCellValue(p.getBenefitAmt()==null? 0.0 : p.getBenefitAmt());
            }
            for (int i=0;i<cols.length;i++) sh.autoSizeColumn(i);
            wb.write(os);
        }
    }

    private String n(String s){ return s==null? "" : s; }
}
