package com.example.successcorner.controller;

import com.example.successcorner.model.Message;
import com.example.successcorner.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ContactController {

    @Autowired
    private MessageService messageService;

    @GetMapping("/contact")
    public String showContactForm(Model model) {
        model.addAttribute("message", new Message());
        return "contact";
    }

    @PostMapping("/contact/send")
    public String sendMessage(@ModelAttribute("message") Message message) {
        messageService.saveMessage(message);
        return "redirect:/contact?success";
    }
}
