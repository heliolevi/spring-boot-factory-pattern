package com.fintech.report.config;

import com.fintech.report.domain.service.ReportGenerator; // Import correto da interface
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class ReportFactory {

    private final Map<String, ReportGenerator> reportGenerators;

    public ReportFactory(Map<String, ReportGenerator> reportGenerators) {
        this.reportGenerators = reportGenerators;
    }

    public ReportGenerator getReport(String format) {
        ReportGenerator generator = reportGenerators.get(format.toLowerCase());
        if (generator == null) {
            throw new IllegalArgumentException("Formato inválido: " + format);
        }
        return generator;
    }
}