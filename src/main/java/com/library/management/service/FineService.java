package com.library.management.service;

import com.library.management.entity.Fine;
import com.library.management.repository.FineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FineService {

    @Autowired
    private FineRepository fineRepository;

    // Save a fine
    public Fine saveFine(Fine fine) {
        return fineRepository.save(fine);
    }

    // Get all fines
    public List<Fine> getAllFines() {
        return fineRepository.findAll();
    }

    // Get fine by ID
    public Fine getFineById(Long id) {
        return fineRepository.findById(id).orElse(null);
    }

    // Mark fine as paid
    public Fine payFine(Long id) {

        Fine fine = fineRepository.findById(id).orElse(null);

        if (fine != null) {
            fine.setPaid(true);
            return fineRepository.save(fine);
        }

        return null;
    }
}