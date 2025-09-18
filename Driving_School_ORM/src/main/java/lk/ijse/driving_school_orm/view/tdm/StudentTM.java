package lk.ijse.driving_school_orm.view.tdm;

import lombok.*;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class StudentTM {
        private Long id;
        private String name;
        private String email;
        private String phone;
        private String address;
        private Date date_of_birth;
        private Date registration_date;
    }

