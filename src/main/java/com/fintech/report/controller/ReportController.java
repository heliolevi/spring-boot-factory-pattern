package com.fintech.report.controller;


import com.fintech.report.domain.service.ReportGenerator;
import com.fintech.report.config.ReportFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/reports")
public class ReportController {

    private final ReportFactory reportFactory;

    public ReportController(ReportFactory reportFactory) {
        this.reportFactory = reportFactory;
    }

    @PostMapping("/{format}")
    public String createReport(@PathVariable String format, @RequestBody String data){

        ReportGenerator generator = reportFactory.getReport(format);
        generator.generate(data);
        return "Relatório " + format.toUpperCase() + " processado com sucesso!";
    }
}