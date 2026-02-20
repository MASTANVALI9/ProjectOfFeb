package projectfeb1.Config.services;

//import Config.StudentMapper;
import projectfeb1.Config.Dto.Request.StudentRequest;
import projectfeb1.Config.Dto.Response.StudentResponse;
import projectfeb1.Config.Entity.Student;
import projectfeb1.Config.Repository.StudentRepository;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class StudentService implements  StudentServiceInterface{

private static final Logger log = LoggerFactory.getLogger(StudentService.class);
private final StudentRepository studentRepository;
//private final StudentMapper studentMapper;


 public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;

    }

    @Override
    public List<StudentResponse> getAllStudents() {
     log.info("fetching all students data using getall ");
        List<Student> student = studentRepository.findAll();

        return student.stream()
                .map(students -> StudentResponse.builder()
                .id(students.getId())
                .name(students.getName())
                .email(students.getEmail())
                .age(students.getAge())
                .build()).toList();
        }
    @Override
    public StudentResponse getStudentById(Long id){
     log.info("the student data is fetching by id {}", id);
     Student student = studentRepository.findById(id)
             .orElseThrow(()-> new RuntimeException("Employee not found"));

     return StudentResponse.builder()
             .id(student.getId())
             .name(student.getName())
             .email(student.getEmail())
             .age(student.getAge())
             .build();

    }
    @Override
    public StudentResponse createStudent(StudentRequest studentRequest){
        if(studentRepository.existsByEmail(studentRequest.getEmail())){
           log.warn("the user is already registered: {}", studentRequest.getEmail());
           throw new RuntimeException("user already Registered");
        }
        Student student = new Student();
        student.setName((studentRequest.getName()));
        student.setEmail(studentRequest.getEmail());
        student.setAge(studentRequest.getAge());
        Student savedStudent = studentRepository.save(student);
        log.info("Successfully registered new student: {}", studentRequest.getEmail());
        return StudentResponse.builder()
                .id(savedStudent.getId())
                .name(savedStudent.getName())
                .email(savedStudent.getEmail())
                .age(savedStudent.getAge())
                .build();
    }
    public StudentResponse getByemail(String email){
        log.info("Fetching the student by email {}", email);
        Student student = studentRepository.findByEmail(email)
                .orElseThrow(()->{
                    log.error("student not foudn with email{}", email);
                    return new RuntimeException("student not found with email: "+email);
                });

        log.info("student found successfully: {}", email);
        return StudentResponse.builder()
                .id(student.getId())
                .name(student.getName())
                .email(student.getEmail())
                .age(student.getAge()).build();
    }
    public StudentResponse updateStudent(Long id,StudentRequest studentRequest){
     log.info("updating student details at updatestudent.......");
     Student existingStudent = studentRepository.findById(id)
             .orElseThrow(()-> new RuntimeException("student is not found with id : "+id));
     existingStudent.setName(studentRequest.getName());
     existingStudent.setEmail(studentRequest.getEmail());
     existingStudent.setAge((studentRequest.getAge()));
     Student updatedStudent = studentRepository.save(existingStudent);

     log.info("the user details is updated now successfully {} ",id);

     return StudentResponse.builder()
             .id(updatedStudent.getId())
                     .name(updatedStudent.getName())
                     .email(updatedStudent.getEmail())
                     .age(updatedStudent.getAge()
             ).build();
    }
    }

