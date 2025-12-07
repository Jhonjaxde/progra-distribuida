package com.prog.distribuida.books.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Entity
@Table(name = "books")
@Getter@Setter
@ToString
public class Book {
    @Id
    private String isbn;
    private String title;
    @Column(precision = 38, scale = 2, nullable = false)
    private BigDecimal price;
    @OneToOne(mappedBy = "book")
    private Inventory inventory;

}
