package com.example.splitwisedec2025.customObjects;

import com.example.splitwisedec2025.models.User;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Transaction {
    private User from;
    private User to;
    private Double amount;
}
