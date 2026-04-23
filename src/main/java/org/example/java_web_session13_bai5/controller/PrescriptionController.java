package org.example.java_web_session13_bai5.controller;

import lombok.RequiredArgsConstructor;
import org.example.java_web_session13_bai5.model.Prescription;
import org.example.java_web_session13_bai5.model.PrescriptionDetail;
import org.example.java_web_session13_bai5.service.PrescriptionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/prescriptions")
public class PrescriptionController {

    private final PrescriptionService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", service.getAll());
        return "prescription-list";
    }

    @GetMapping("/search")
    public String search(@RequestParam String patientId, Model model) {
        model.addAttribute("list", service.search(patientId));
        return "prescription-list";
    }

    @GetMapping("/add")
    public String form(Model model) {
        model.addAttribute("prescription", new Prescription());
        return "prescription-form";
    }

    @PostMapping("/add")
    public String save(@ModelAttribute Prescription p, Model model) {

        for (PrescriptionDetail d : p.getDetails()) {
            if (d.getQuantity() < 0) {
                model.addAttribute("error", "Số lượng không được âm");
                return "prescription-form";
            }
        }

        service.save(p);
        return "redirect:/prescriptions";
    }
}
