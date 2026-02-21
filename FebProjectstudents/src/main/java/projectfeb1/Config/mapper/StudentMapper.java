package projectfeb1.Config.mapper;

import projectfeb1.Config.Dto.Response.StudentResponse;
import projectfeb1.Config.Entity.Student;


public class StudentMapper {
    public static StudentResponse studentResponse(Student student){
        return StudentResponse.Builder()
                .id(student.getId())
                .name(student.getName())
                .email(student.getEmail())
                .age(student.getAge()).build();
    }
}
