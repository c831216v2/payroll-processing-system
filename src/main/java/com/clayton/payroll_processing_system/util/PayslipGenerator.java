package com.clayton.payroll_processing_system.util;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.clayton.payroll_processing_system.entity.PayrollRecord;
//import payroll_processing_system.entity.PayrollRecord;

import java.io.FileOutputStream;

public class PayslipGenerator {

    public static void generatePdf(PayrollRecord record) throws Exception {
        Document document = new Document();
        PdfWriter.getInstance(document, new FileOutputStream("payslips/payslip_" + record.getEmployeeId() + ".pdf"));
        document.open();
        document.add(new Paragraph("Employee ID: " + record.getEmployeeId()));
        document.add(new Paragraph("Gross Salary: " + record.getGrossSalary()));
        document.add(new Paragraph("Net Salary: " + record.getNetSalary()));
        document.add(new Paragraph("Tax: " + record.getTax()));
        document.close();
    }
}
