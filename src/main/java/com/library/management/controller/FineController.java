package com.library.management.controller;

import com.library.management.entity.Fine;
import com.library.management.service.FineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fines")
public class FineController {

    @Autowired
    private FineService fineService;

    // Get all fines
    @GetMapping
    public List<Fine> getAllFines() {
        return fineService.getAllFines();
    }

    // Get fine by ID
    @GetMapping("/{id}")
    public Fine getFineById(@PathVariable Long id) {
        return fineService.getFineById(id);
    }

    // Pay a fine
    @PutMapping("/pay/{id}")
    public Fine payFine(@PathVariable Long id) {
        return fineService.payFine(id);
    }
}