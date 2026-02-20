package projectfeb1.Config.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "students")
@Data
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
//    @Column(nullable = false)
//    private String regno;

    @Column(name = "name",nullable = false)
    private String name;
    @Column(name = "email", nullable = false)
    private String email;
    @Column(name = "age")
    private int age;
}
