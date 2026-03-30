package com.example.expense.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Date;

@Entity
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double amount;

    private  String type; // income / expense

    private String category;

    private  String note;

    private Date date;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    // getter setter
    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public double getAmount() { return amount; }

    public void setAmount(double amount) { this.amount = amount; }

    public String getType() { return type; }

    public void setType(String type) { this.type = type; }

    public String getCategory() { return category; }

    public void setCategory(String category) { this.category = category; }

    public String getNote() { return note; }

    public void setNote(String note) { this.note = note; }

    public Date getDate() { return date; }

    public void setDate(Date date) { this.date = date; }

    public User getUser() { return user; }

    public void setUser(User user) { this.user = user; }


}
