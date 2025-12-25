package com.example.splitwisedec2025.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class User extends BaseModel {
    private String name;
    private String password;
    private String phno;

    //@ManyToMany(mappedBy = "members")
    //private List<Group> groups;
}
