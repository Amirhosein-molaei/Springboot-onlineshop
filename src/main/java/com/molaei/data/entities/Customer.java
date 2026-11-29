package com.molaei.data.entities;

import com.molaei.validators.Phone;
import lombok.*;

import javax.persistence.*;
import javax.validation.Valid;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;
import java.io.Serializable;

@Entity
@Getter
@Setter
public class Customer implements Serializable {
    private static final Long serialVersionUID = 3L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    @NotEmpty
    @Size(min = 3, max = 30)
    private String customerName;

    @NotEmpty
    @Email
    private String customerEmail;

    @NotEmpty
    @Phone
    private String customerPhoneNumebr;

    @NotEmpty
    private String username;
    @NotEmpty
    private String password;

    private boolean enabled;

    @Valid
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "shippingAddressId")
    private ShippingAddress shippingAddress;

    @Valid
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "billingAddressId")
    private BillingAddress billingAddress;

    @OneToOne
    @JoinColumn(name="cardId")
    private Card card;
}
