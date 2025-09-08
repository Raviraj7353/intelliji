package com.xworkz.store.validator;

import com.xworkz.store.app.Application;

public class AppValidator {



    public boolean validateApplicationInfo(Application application){
    boolean appValidate=false;
    boolean isIdValid=false;
    boolean applicationNameValid=false;
    boolean appVersion=false;
    boolean updatedOn=false;
    boolean downloads=false;
    boolean downloadSize=false;
    boolean requiredOs=false;
    boolean offeredBy=false;
    boolean releasedOn=false;


    if (application.getApplicationId()>0){
        isIdValid=true;
    }else{ System.out.println("Id is not Valid");}



        if (application.getApplicationName()>0){
            applicationNameValid=true;
        }else {
            System.out.println("Name is not valid");}


        if (application.getAppVersion()>0){
              appVersion=true;
        }else {
            System.out.println("App version is not valid");}


        if (application.getUpdatedOn()>0){
            updatedOn=true;
        }else {
            System.out.println("Updated On is not valid");}


        if (application.getDownloads()>0){
             downloads=true;
        }else {
            System.out.println("download is not valid");


            if (application.getDownloadSize()>0){
                 downloadSize=true;
            }else{
                System.out.println("Download Size is not valid");}



            if (application.getRequiredOs()>0){
                requiredOs=true;
            }else {
                System.out.println("Required os is not valid");
            }

            if (application.getOfferedBy()>0){
                offeredBy=true;
            }else{
                System.out.println("Offered By is not valid");
            }



            if (application.getReleasedOn()>0){
                releasedOn=true;
            }else{
                System.out.println("Released on is not valid");
            }


    if (application.getApplicationName()!=null&&!application.getApplicationNmae().isEmty()) {
    if (application.getAppVersion()!=null&&!)
        return appValidate;

    }

}
