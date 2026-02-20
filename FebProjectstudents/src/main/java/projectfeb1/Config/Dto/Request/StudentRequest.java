package projectfeb1.Config.Dto.Request;

import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class StudentRequest {

    private String name;
    private String email;
    private int age;
}
