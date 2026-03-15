package com.kdu.sms.controller;

import com.kdu.sms.audit.AuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/audit")
@RequiredArgsConstructor
public class AuditController {

    private final AuditService auditService;

    @GetMapping
    public String viewAuditLogs(Model model) {
        model.addAttribute("logs", auditService.getAllLogs());
        return "audit/list";
    }
}
