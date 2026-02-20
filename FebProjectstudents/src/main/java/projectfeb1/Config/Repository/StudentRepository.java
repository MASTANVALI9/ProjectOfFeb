package projectfeb1.Config.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import projectfeb1.Config.Entity.Student;


public interface StudentRepository extends JpaRepository<Student,Long> {
    boolean existsByEmail(String email);
    Optional<Student> findById(Long id);

    Optional<Student> findByEmail(String email);
}
