package com.molaei.data.entities;

import lombok.*;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;

@SuppressWarnings("JpaDataSourceORMInspection")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Card extends Audit implements Serializable {

    private static final Long serialVersionUID = 101L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cartId;

    @OneToOne()
    @JoinColumn(name = "customerId")
    private Customer customer;

    @OneToMany(mappedBy = "card")
    private List<CardItem> cardItems;

    private double grandTotal;

}
