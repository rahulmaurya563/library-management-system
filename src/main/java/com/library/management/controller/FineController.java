package com.library.management.controller;

import com.library.management.entity.Fine;
import com.library.management.service.FineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fines")
public class FineController {

    @Autowired
    private FineService fineService;

    // =========================
    // ADMIN ONLY
    // =========================

    // Get all fines
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<Fine> getAllFines() {
        return fineService.getAllFines();
    }

    // Get fine by ID
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public Fine getFineById(@PathVariable Long id) {
        return fineService.getFineById(id);
    }

    // Mark fine as paid
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/pay/{id}")
    public Fine payFine(@PathVariable Long id) {
        return fineService.payFine(id);
    }
}