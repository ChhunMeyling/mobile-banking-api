package kh.edu.cstad.demo.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name= "Accounts")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true,nullable = false,length = 32)
    private String actNo;

    @Column(nullable = false)
    private String actCurrency ;

    @Column(nullable = false)
    private BigDecimal balance;

    @Column(nullable = false)
    private Boolean isDeleted;

    @Column(nullable = false)
    private BigDecimal overLimit;

    @ManyToOne
    //@JoinColumn(name = "id") rename foreign key
    private Customer customer;

    @ManyToOne
    private AccountType accountType;
}
