package com.fintech.report.infrastructure.pdf;

import com.fintech.report.domain.service.ReportGenerator;
import org.springframework.stereotype.Component;

@Component("pdf")
public class PdfReportGenerator implements ReportGenerator {
    public PdfReportGenerator (){
        System.out.println("Criando o PDF... ");
    }
    @Override
    public void generate(String data) {
        System.out.println("Gerando PDF com: " + data);
    }
}