package projectfeb1.Config.services;
import java.util.*;

import projectfeb1.Config.Dto.Request.StudentRequest;
import projectfeb1.Config.Dto.Response.StudentResponse;
import projectfeb1.Config.Entity.Student;


public interface StudentServiceInterface {

     StudentResponse createStudent(StudentRequest studentRequest);
     StudentResponse getStudentById(Long id);
     List<StudentResponse> getAllStudents();



     StudentResponse updateStudent(Long id, StudentRequest studentRequest);
}
