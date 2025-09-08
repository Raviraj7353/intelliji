package com.xworkz.company;

public class Company {



    Project[] projects = new Project[3];
    int index;

    public boolean addProjects(Project project){
        boolean isProjectAdded = false;
        if (project !=null){
            projects[index++]=project;
            isProjectAdded = true;

        }
        else{
            System.out.println("Invalid Project");
        }
        return isProjectAdded;

    }
    public void getAllProject(){
        System.out.println("List of product are:");
        for(Project project:projects)
            System.out.println("The project is:"+project.getProjectId());
}
}
