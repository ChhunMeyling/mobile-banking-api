package kh.edu.cstad.demo.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class KYC {
    @Id
    @Column(name = "customer_id")
    private Integer id;

    @NotBlank
    @Column(name="national_card_id",nullable = false)
    private String nationalCardId;

    @Column(name= "is_verified",nullable = false)

    private Boolean isVerified;

    @Column(name="is_deleted",nullable = false)
    private Boolean isDeleted;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name ="customer_id")
    private Customer customer;

}
