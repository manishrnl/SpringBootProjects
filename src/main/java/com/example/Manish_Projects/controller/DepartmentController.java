package com.example.Manish_Projects.controller;

import com.example.Manish_Projects.dto.DepartmentDTO;
import com.example.Manish_Projects.exceptions.ResourceNotFoundException;
import com.example.Manish_Projects.services.DepartmentServices;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentServices departmentServices;

    public DepartmentController(DepartmentServices departmentServices) {
        this.departmentServices = departmentServices;
    }

    @GetMapping
    public ResponseEntity<List<DepartmentDTO>> getALlDepartments() {
        return ResponseEntity.ok(departmentServices.getALlDepartments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentDTO> getDepartmentById(@PathVariable Long id) {
        Optional<DepartmentDTO> departmentDTO = departmentServices.getDepartmentById(id);
        return departmentDTO
                .map(departmentDTO1 -> ResponseEntity.ok(departmentDTO1))
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found for " +
                        "the given id " + id));
    }

    @PostMapping
    public ResponseEntity<DepartmentDTO> createNewDepartments(@RequestBody @Valid DepartmentDTO inputDTO) {
        DepartmentDTO create = departmentServices.createNewDepartments(inputDTO);
        return new ResponseEntity<>(create, HttpStatus.CREATED);
    }

    //This function creates new Department if not exists or update the Departments if is
    // presents . Also, if some of the data is not given then it overwrites to null value
    @PutMapping("/{id}")
    public ResponseEntity<DepartmentDTO> updateDepartmentById(@RequestBody @Valid DepartmentDTO updateDept, @PathVariable Long id) {
        return ResponseEntity.ok(departmentServices.updateDepartmentById(id, updateDept));
    }

    //This updates partial Data . If not given it will not overwrite to null as in case of
// PutMapping
    @PatchMapping("/{id}")
    public ResponseEntity<DepartmentDTO> updatePartialById(@RequestBody Map<String,Object> departmentDTO,
                                                           @PathVariable Long id) {
        DepartmentDTO found = departmentServices.updatePartialById(id, departmentDTO);
        if (found == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(found);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteById(@PathVariable Long id) {
        boolean gotDeleted = departmentServices.deleteById(id);
        if (gotDeleted) return ResponseEntity.ok(true);
        return ResponseEntity.notFound().build();
    }

}
