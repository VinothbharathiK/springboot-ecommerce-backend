package com.vinoth.ecommerce.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "user_id_seq")
    @SequenceGenerator(name = "user_id_seq", sequenceName = "user_id_seq",initialValue = 1 , allocationSize = 1)
    private Long userId;
    private String name;
    private String email;
    private String password;

    @OneToMany(mappedBy = "user")
    @JsonManagedReference("user-address")
    private List<Address> addresses;

    @OneToMany(mappedBy = "user")
    @JsonManagedReference("user-payment")
    private List<Payment> payments;

    @OneToOne(mappedBy = "user")
    @JsonManagedReference("user-cart")
    private Cart cart;

    @OneToMany(mappedBy = "user")
    @JsonManagedReference("user-order")
    private List<OrderDetails> orders;

}
