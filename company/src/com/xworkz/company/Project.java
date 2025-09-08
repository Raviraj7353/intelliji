package com.xworkz.company;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Project {

    private  int  projectId;
    private String projectName;
    private String description;
    private String projectCode;
    private int durationDays;
    private  String managerName;
}