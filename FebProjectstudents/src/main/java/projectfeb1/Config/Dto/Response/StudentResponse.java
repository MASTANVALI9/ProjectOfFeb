package projectfeb1.Config.Dto.Response;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class StudentResponse {
    private Long id;
    private String name;
    private String email;
    private int age;
}
