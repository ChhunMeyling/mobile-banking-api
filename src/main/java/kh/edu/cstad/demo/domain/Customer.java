package kh.edu.cstad.demo.domain;

import jakarta.persistence.*;
import lombok.Generated;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity // Create Table
@Table(name="customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private String fullName;

    @Column(length = 15, nullable = false)
    private String gender ;

    @Column(unique = true)
    private String email ;

    @Column(unique = true,name = "phone_number")
    private String phoneNumber  ;

    @Column(columnDefinition = "TEXT")
    private String remark  ;

    @Column(nullable = false)
    private Boolean isDeleted;

    @Column(nullable = false)
    private String Segment;

    @OneToMany(mappedBy = "customer")
    private List<Account> acc ;

    @OneToOne(mappedBy = "customer",cascade = CascadeType.ALL,orphanRemoval = true,fetch = FetchType.LAZY)
    private KYC kyc;

}
