package com.serena.bookstore.persistence.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "title", nullable = false, length = 50)
    private String title;

    @Column(name = "author", nullable = false, length = 50)
    private String author;

    @Column(name = "publish_date", nullable = false)
    private LocalDate publishDate;

    @Column(name = "price", nullable = false)
    private Float price;

    @Column(name = "discount")
    private Float discount;

    @Column(name = "inventory", nullable = false)
    private Integer inventory;

    @Column(name = "brief", length = 500)
    private String brief;

    @Lob
    @Column(name = "detail")
    private String detail;

    @Column(name = "is_new")
    private Boolean isNew;

    @Column(name = "is_hot")
    private Boolean isHot;

    @Column(name = "is_special_offer")
    private Boolean isSpecialOffer;

    @Column(name = "img", length = 258)
    private String img;

    @Column(name = "img_big", length = 250)
    private String imgBig;

    @Column(name = "slogan", length = 300)
    private String slogan;

}