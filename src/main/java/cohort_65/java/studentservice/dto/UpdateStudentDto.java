package cohort_65.java.studentservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateStudentDto { //оставляем только изменяемые поля (firstName и lastName
    private String firstName;
    private String lastName;
}
