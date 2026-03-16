package com.flatirons.interviewmanagement.entity;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name="interviewers")
public class Interviewer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    private String department;

    private String expertise;

    @ManyToMany(mappedBy="interviewers")
    private Set<Interview> interviews;

    public Long getId() {
    return id;
}
}