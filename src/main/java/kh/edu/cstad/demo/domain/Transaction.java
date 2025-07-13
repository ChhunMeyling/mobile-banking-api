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
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer transactionId;

    @Column(nullable = false)
    private BigDecimal amount;

    @ManyToOne
    @JoinColumn(nullable = false,name= "sender_id")
    private Account sender;

    @ManyToOne
    @JoinColumn(nullable = false,name = "receicer_id")
    private Account receiver;

    @Column(nullable = false)
    private String remark ;

    @OneToOne(mappedBy = "transaction")
    @JoinColumn(name = "transaction_type_id", nullable = false)
    private TransactionType transactionType;

}
