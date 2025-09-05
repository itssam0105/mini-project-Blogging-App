package com.excelr.util;

import java.io.OutputStream;
import java.util.List;

import com.excelr.entity.CitizenPlan;
import com.lowagie.text.*;
import com.lowagie.text.pdf.*;

public class PdfGenerator {

    public void write(List<CitizenPlan> data, OutputStream os) throws Exception {
        Document doc = new Document(PageSize.A4.rotate());
        PdfWriter.getInstance(doc, os);
        doc.open();

        Font titleFont = new Font(Font.HELVETICA, 16, Font.BOLD);
        Paragraph title = new Paragraph("Citizen Plans Report", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        title.setSpacingAfter(10f);
        doc.add(title);

        PdfPTable table = new PdfPTable(8);
        table.setWidthPercentage(100f);
        table.setWidths(new float[]{1.2f,3f,1.5f,2.5f,2.5f,2f,2f,2f});

        String[] headers = {"Id","Holder","Gender","Plan Name","Plan Status","Start Date","End Date","Benefit Amt"};
        for (String h : headers) {
            PdfPCell cell = new PdfPCell(new Phrase(h));
            cell.setBackgroundColor(Color.LIGHT_GRAY);
            table.addCell(cell);
        }

        for (CitizenPlan p : data) {
            table.addCell(String.valueOf(p.getId()==null?0:p.getId()));
            table.addCell(n(p.getCitizenName()));
            table.addCell(n(p.getGender()));
            table.addCell(n(p.getPlanName()));
            table.addCell(n(p.getPlanStatus()));
            table.addCell(p.getPlanStartDate()==null? "" : p.getPlanStartDate().toString());
            table.addCell(p.getPlanEndDate()==null? "" : p.getPlanEndDate().toString());
            table.addCell(p.getBenefitAmt()==null? "" : String.valueOf(p.getBenefitAmt()));
        }

        doc.add(table);
        doc.close();
    }

    private String n(String s){ return s==null? "" : s; }
}
