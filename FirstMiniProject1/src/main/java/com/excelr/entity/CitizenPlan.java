import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "CITIZEN_PLAN")
@Getter @Setter
public class CitizenPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String citizenName;       // holder name
    private String gender;            // Male / Fe-Male
    private String planName;          // e.g. Cash, Food, Medical, Employment
    private String planStatus;        // Approved / Denied / Terminated

    private LocalDate planStartDate;
    private LocalDate planEndDate;

    private Double benefitAmt;        // nullable for Denied/Terminated
}
