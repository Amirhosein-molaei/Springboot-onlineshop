package com.molaei.data.entities;

import lombok.*;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("JpaDataSourceORMInspection")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerContact extends Audit implements Serializable {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long contactId;

    @Lob
    private String contactInfo;

    @Temporal(TemporalType.TIMESTAMP)
    private Date date;

    @OneToOne
    @JoinColumn(name="customerId")
    private Customer customer;
}
