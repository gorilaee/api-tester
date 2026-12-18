package com.example.apityster.controller;

import com.example.apityster.model.ApiExecutionHistory;
import com.example.apityster.service.ApiExecutionHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/history")
public class HistoryController {

    @Autowired
    private ApiExecutionHistoryService historyService;

    @GetMapping
    public String listHistory(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        if (userDetails != null) {
            List<ApiExecutionHistory> historyList = historyService.getHistoryByUser(userDetails.getUsername());
            model.addAttribute("historyList", historyList);
            model.addAttribute("username", userDetails.getUsername());
        }
        return "history/index";
    }

    @GetMapping("/detail/{id}")
    public String historyDetail(@PathVariable Long id, Model model, @AuthenticationPrincipal UserDetails userDetails) {
        if (userDetails != null) {
            ApiExecutionHistory history = historyService.getHistoryByIdAndUser(id, userDetails.getUsername());
            model.addAttribute("history", history);
            model.addAttribute("username", userDetails.getUsername());
        }
        return "history/detail";
    }

    @GetMapping("/clear")
    public String clearHistory(@AuthenticationPrincipal UserDetails userDetails) {
        if (userDetails != null) {
            historyService.clearHistory(userDetails.getUsername());
        }
        return "redirect:/history";
    }
}
