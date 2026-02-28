package com.backend_journey.hospitalsphere.controller;

import com.backend_journey.hospitalsphere.enumPack.Shift;
import com.backend_journey.hospitalsphere.enumPack.StaffRole;
import com.backend_journey.hospitalsphere.requestDto.StaffRequest;
import com.backend_journey.hospitalsphere.responseDto.StaffResponse;
import com.backend_journey.hospitalsphere.service.StaffService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/staff")
@RequiredArgsConstructor
public class StaffController {

    private final StaffService staffService;

    @PostMapping
    public ResponseEntity<StaffResponse> create(@RequestBody StaffRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(staffService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<StaffResponse>> getAll() {
        return ResponseEntity.ok(staffService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StaffResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(staffService.getById(id));
    }

    @GetMapping("/role/{role}")
    public ResponseEntity<List<StaffResponse>> getByRole(@PathVariable StaffRole role) {
        return ResponseEntity.ok(staffService.getByRole(role));
    }

    @GetMapping("/shift/{shift}")
    public ResponseEntity<List<StaffResponse>> getByShift(@PathVariable Shift shift) {
        return ResponseEntity.ok(staffService.getByShift(shift));
    }

    @GetMapping("/department/{departmentId}")
    public ResponseEntity<List<StaffResponse>> getByDepartment(@PathVariable Long departmentId) {
        return ResponseEntity.ok(staffService.getByDepartment(departmentId));
    }

    @GetMapping("/technicians")
    public ResponseEntity<List<StaffResponse>> getTechnicians() {
        return ResponseEntity.ok(staffService.getTechnicians());
    }

    @PutMapping("/{id}")
    public ResponseEntity<StaffResponse> update(@PathVariable Long id,
                                                @RequestBody StaffRequest request) {
        return ResponseEntity.ok(staffService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        staffService.delete(id);
        return ResponseEntity.ok("Staff deleted successfully");
    }
}