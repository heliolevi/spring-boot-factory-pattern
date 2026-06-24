package com.fintech.report.infrastructure.json;

import com.fintech.report.domain.service.ReportGenerator;
import org.springframework.stereotype.Component;

@Component("json")
public class JsonReportGenerator implements ReportGenerator {

    public JsonReportGenerator() {
        System.out.println("Criando o JSON...");
    }

    @Override
    public void generate(String data) {
        System.out.println("JSON: " + data);
    }
}