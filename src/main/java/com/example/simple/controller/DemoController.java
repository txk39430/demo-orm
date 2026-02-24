package com.example.simple.controller;

import com.example.simple.domain.*;
import com.example.simple.repo.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class DemoController {

    private final StudentRepo studentRepo;
    private final TeacherRepo teacherRepo;
    private final DepartmentRepo departmentRepo;
    private final CarRepo carRepo;

    public DemoController(StudentRepo studentRepo, TeacherRepo teacherRepo,
                          DepartmentRepo departmentRepo, CarRepo carRepo) {
        this.studentRepo = studentRepo;
        this.teacherRepo = teacherRepo;
        this.departmentRepo = departmentRepo;
        this.carRepo = carRepo;
    }

    // ---- Posting ----
    @PostMapping("/students")
    public Student createStudent(@RequestParam String name, @RequestParam String studentId) {
        return studentRepo.save(new Student(name, studentId));
    }

    @PostMapping("/teachers")
    public Teacher createTeacher(@RequestParam String name, @RequestParam String specialty) {
        return teacherRepo.save(new Teacher(name, specialty));
    }

    @PostMapping("/departments")
    public Department createDepartment(@RequestParam String name) {
        return departmentRepo.save(new Department(name));
    }

    @PostMapping("/cars")
    public Car createCar(@RequestParam String brand, @RequestParam String engineModel) {
        return carRepo.save(new Car(brand, engineModel));
    }

    // ---- Association: teacher adds student ----
    @PostMapping("/teachers/{teacherId}/students/{studentId}")
    public Teacher addStudentToTeacher(@PathVariable Long teacherId, @PathVariable Long studentId) {
        Teacher t = teacherRepo.findById(teacherId).orElseThrow();
        Student s = studentRepo.findById(studentId).orElseThrow();
        t.addStudent(s);
        return teacherRepo.save(t);
    }

    // ---- Aggregation: department adds teacher ----
    @PostMapping("/departments/{deptId}/teachers/{teacherId}")
    public Department addTeacherToDepartment(@PathVariable Long deptId, @PathVariable Long teacherId) {
        Department d = departmentRepo.findById(deptId).orElseThrow();
        Teacher t = teacherRepo.findById(teacherId).orElseThrow();

        // show both sides
        d.addTeacher(t);
        t.setDepartment(d);

        teacherRepo.save(t);
        return departmentRepo.save(d);
    }

    // ---- Reading ----
    @GetMapping("/students/{id}")
    public Student getStudent(@PathVariable Long id) { return studentRepo.findById(id).orElseThrow(); }

    @GetMapping("/teachers/{id}")
    public Teacher getTeacher(@PathVariable Long id) { return teacherRepo.findById(id).orElseThrow(); }

    @GetMapping("/departments/{id}")
    public Department getDepartment(@PathVariable Long id) { return departmentRepo.findById(id).orElseThrow(); }

    @GetMapping("/cars/{id}")
    public Car getCar(@PathVariable Long id) { return carRepo.findById(id).orElseThrow(); }
}