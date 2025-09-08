package com.xworkz.store.playstore1;

import com.xworkz.store.app.Application;
import com.xworkz.store.validator.AppValidator;

public class PlayStore {

    Application application;




    public boolean addApplication(Application application){
        boolean isApplicationAdded=false;
        boolean isApplicationInfoValid=false;

        AppValidator appValidator=new AppValidator();

        isApplicationInfoValid=   appValidator.validateApplicationInfo(application);

        if (isApplicationInfoValid){
            this.application=application;
            application=true;
        }
        return isApplicationAdded;

        public void getInfo() {

            System.out.println("Application Id:" + application.getApplicationId());
            System.out.println("Application Name:" + application.getApplicationName());
            System.out.println("Application AppVersion is: " + application.getAppVersion());
            System.out.println("Application Updated on: " + application.getUpdatedOn());
            System.out.println("Application downloads is: " + application.getDownloads());
            System.out.println("Application Download size is: " + application.getDownloadSize());
            System.out.println("Application Required os is: " + application.getRequiredOs());
            System.out.println("Application Offered By: " + application.getOfferedBy());
            System.out.println("Application Released on: " + application.getReleasedOn());

        }
            public boolean updateProductPrice(double price){
                boolean isPriceUpdate=false;
            if(prise>0) {
                product.setPrice(price);
                isPriceUpdate = true;
            }
             return  isPriceUpdate;

            }

            }

    }

}

