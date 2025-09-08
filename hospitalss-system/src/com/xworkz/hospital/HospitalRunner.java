package com.xworkz.hospital;

import java.util.Scanner;

public class HospitalRunner {

        public static void main(String[] args) {
            Scanner scanner=new Scanner(System.in);
            System.out.println("Enter the no of  patients to be added ");
            int size = scanner.nextInt();
            Hospital hospital=new Hospital(size);
            System.out.println("The patient available are: "+hospital.patients.length);
            for (int i=0;i<size;i++) {

                Patient patient = new Patient();
                System.out.println("Enter the patient Id");
                patient.setPatientId(scanner.nextInt());
                System.out.println("Enter the patient name");
                patient.setPatientName(scanner.next());
                System.out.println("Enter the patient age");
                patient.setAge(scanner.nextInt());
                Patient patient1 = new Patient();
            }
           /* patient1.setPatientId(2);
            patient1.setPatientName("mayura");
            patient1.setAge(55);
            Patient patient2 = new Patient();

            patient2.setPatientId(3);
            patient2.setPatientName("deeksha");

            Hospital hospital = new Hospital();
            hospital.addPatient(patient);
            hospital.addPatient(patient1);
            hospital.addPatient(patient2);


            boolean ageupdated = hospital.updatePatientAgeById(56 ,1);
            System.out.println(ageupdated);*/


            hospital.getAllPatients();


}
    }


