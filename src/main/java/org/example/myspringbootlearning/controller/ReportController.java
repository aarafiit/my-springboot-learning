package org.example.myspringbootlearning.controller;

import lombok.RequiredArgsConstructor;
import org.example.myspringbootlearning.service.ReportService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;


    @GetMapping("/report/{name}")
    public void generateReport(@PathVariable String name){
        reportService.generateReport(name);
    }

}
