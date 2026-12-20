package com.example.studentapi.controller;

import com.example.studentapi.model.Student;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    // In-memory storage (a database is not required for this assignment).
    // LinkedHashMap keeps insertion order so "get all" returns students in the order they were added.
    private final Map<Integer, Student> students = new LinkedHashMap<>();

    // 1. Add a student  ->  POST /api/students
    @PostMapping
    public synchronized ResponseEntity<?> addStudent(@Valid @RequestBody Student student) {
        if (student.getId() == null || student.getId() <= 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "id is required and must be a positive number"));
        }
        if (students.containsKey(student.getId())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "Student with id " + student.getId() + " already exists"));
        }
        students.put(student.getId(), student);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);   // 201 Created
    }

    // 2. View all students  ->  GET /api/students
    @GetMapping
    public synchronized ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(new ArrayList<>(students.values()));     // 200 OK
    }

    // 3. View student by ID  ->  GET /api/students/{id}
    @GetMapping("/{id}")
    public synchronized ResponseEntity<?> getStudentById(@PathVariable Integer id) {
        Student student = students.get(id);
        if (student == null) {
            return notFound(id);                                          // 404 Not Found
        }
        return ResponseEntity.ok(student);                                // 200 OK
    }

    // 4. Update student  ->  PUT /api/students/{id}
    @PutMapping("/{id}")
    public synchronized ResponseEntity<?> updateStudent(@PathVariable Integer id,
                                                        @Valid @RequestBody Student updated) {
        Student existing = students.get(id);
        if (existing == null) {
            return notFound(id);                                          // 404 Not Found
        }
        // The id in the URL is the source of truth; it cannot be changed through the body.
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setDepartment(updated.getDepartment());
        existing.setSemester(updated.getSemester());
        return ResponseEntity.ok(existing);                               // 200 OK
    }

    // 5. Delete student  ->  DELETE /api/students/{id}
    @DeleteMapping("/{id}")
    public synchronized ResponseEntity<?> deleteStudent(@PathVariable Integer id) {
        Student removed = students.remove(id);
        if (removed == null) {
            return notFound(id);                                          // 404 Not Found
        }
        return ResponseEntity.ok(Map.of("message", "Student with id " + id + " deleted successfully"));
    }

    private ResponseEntity<Map<String, String>> notFound(Integer id) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Student with id " + id + " not found"));
    }
}
