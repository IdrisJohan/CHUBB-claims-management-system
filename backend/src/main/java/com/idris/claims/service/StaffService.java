package com.idris.claims.service;

import com.idris.claims.entity.Staff;
import com.idris.claims.repository.StaffRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StaffService {

    private final StaffRepository staffRepository;

    public StaffService(StaffRepository staffRepository) {
        this.staffRepository = staffRepository;
    }

    public List<Staff> getAllStaff() {
        return staffRepository.findAll();
    }

    public Staff createStaff(Staff staff) {
        return staffRepository.save(staff);
    }
}