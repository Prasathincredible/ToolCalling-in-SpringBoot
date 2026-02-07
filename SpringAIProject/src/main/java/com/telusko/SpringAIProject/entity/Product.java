package com.telusko.SpringAIProject.entity;

import jakarta.persistence.*;

import javax.validation.constraints.NotNull;

@Entity
public class Product {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @NotNull
    String name;

    @NotNull
    String decription;

    @NotNull
    Double price;

}
