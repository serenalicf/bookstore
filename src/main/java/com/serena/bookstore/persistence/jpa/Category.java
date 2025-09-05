package com.serena.bookstore.persistence.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "category")
public class Category {
    @Id
    @Column(name = "id", nullable = false)
    private Short id;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Column(name = "root")
    private Boolean root;

    @ManyToOne(fetch = FetchType.EAGER) //child category to parent category
    @JoinColumn(name = "parent_id")//foreign key
    private Category parent;

}