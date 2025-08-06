package com.example.job_platfom.Security;


import com.example.job_platfom.Entity.PaidSubscription;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

public class InvoiceGenerator {
    public static ByteArrayInputStream generateInvoice(PaidSubscription paidSubscription) {
        Document document = new Document();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            // Create a PDF writer that writes to the ByteArrayOutputStream
            com.itextpdf.text.pdf.PdfWriter.getInstance(document, byteArrayOutputStream);
            document.open();

            Font font = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLDITALIC);

            Paragraph title = new Paragraph("Invoice for Paid Subscription", font);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);
            document.add(new Paragraph(" ")); // Add a blank line

            PdfPTable table = new PdfPTable(2);
            table.setWidthPercentage(80);
            table.setSpacingBefore(10f);

            table.addCell("Subscription ID");
            table.addCell(paidSubscription.getId().toString());
            table.addCell("Recruiter ID");
            table.addCell(paidSubscription.getRecruiterId().toString());
            table.addCell("Employer ID");
            table.addCell(paidSubscription.getEmployerId().toString());
            table.addCell("Plan ID");
            table.addCell(paidSubscription.getPlanId().toString());
            table.addCell("Amount");
            table.addCell(paidSubscription.getAmountPaid().toString());
            table.addCell("Currency");
            table.addCell(paidSubscription.getCurrency());
            table.addCell("payment Status");
            table.addCell(paidSubscription.getPaymentStatus().toString());

//            DateTimeFormat dateFormat = DateTimeFormat.ofPattern("yyyy-MM-dd");
            table.addCell("Start Date");
            table.addCell(paidSubscription.getStartDate());
            table.addCell("End Date");
            table.addCell(paidSubscription.getEndDate());
            table.addCell("User Email");
            table.addCell(paidSubscription.getUserEmail());

            document.add(table);
            document.close();


        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ByteArrayInputStream(byteArrayOutputStream.toByteArray());

    }
}
