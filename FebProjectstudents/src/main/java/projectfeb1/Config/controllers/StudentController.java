package projectfeb1.Config.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import projectfeb1.Config.Dto.Request.StudentRequest;
import projectfeb1.Config.Dto.Response.StudentResponse;
import projectfeb1.Config.Entity.Student;
import projectfeb1.Config.services.StudentService;

@RestController
@RequestMapping("/kvsrit/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<StudentResponse>> getAllStudents(){
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<StudentResponse> getById(@PathVariable("id") Long id){
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<StudentResponse> getStudentByEmail(@PathVariable("email") String email){
        return ResponseEntity.ok(studentService.getByemail(email));
    }
    @PostMapping("/create")
    public ResponseEntity<StudentResponse> Createstudent(@RequestBody StudentRequest studentRequest){
        return ResponseEntity.ok(studentService.createStudent(studentRequest));
    }
    @PutMapping("/update/{id}")
    public StudentResponse updateStudent(@PathVariable Long id, @RequestBody StudentRequest studentRequest) {
        return studentService.updateStudent(id, studentRequest);
    }

}
