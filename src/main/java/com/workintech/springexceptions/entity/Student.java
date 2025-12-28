package com.workintech.springexceptions.entity;

import lombok.*;
/*
@Getter
@Setter
@EqualsAndHashCode
@ToString*/

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Student {
    private long id;
    private String firstName;
    private String lastName;
    private int grade;
    private boolean isSuccesful;
}
