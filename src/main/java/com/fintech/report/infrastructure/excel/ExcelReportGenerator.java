package com.fintech.report.infrastructure.excel;


import com.fintech.report.domain.service.ReportGenerator;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class ExcelReportGenerator implements ReportGenerator {
    public ExcelReportGenerator(){
        System.out.println("Criando NOvO bean de excel... ");
    }
    @Override
    public void generate(String data) {
        System.out.println("Gerando excel com: " + data);
    }
}
