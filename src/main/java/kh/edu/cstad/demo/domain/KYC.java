package kh.edu.cstad.demo.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class KYC {
    @Id

    private String id;
    private String nationalCardId;
    private Boolean isVerified;
    private Boolean isDeleted;

    @OneToOne(mappedBy = "kyc")
    @MapsId
    @JoinColumn(name ="customer_id")
    private Customer customer;

}
