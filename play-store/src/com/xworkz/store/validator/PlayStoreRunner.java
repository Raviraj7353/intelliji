package com.xworkz.store.validator;

import com.xworkz.store.app.Application;
import com.xworkz.store.playstore1.PlayStore;

public class PlayStoreRunner {


    public static void main(String[] args) {


        Application application=new Application();
        application.setApplicationId(1);
        application.setApplicationName("WatsApp");
        application.setAppVersion("2.25.21.82");
        application.setUpdatedOn("4-08-2025");
        application.setDownloads(1000000L);
        application.setDownloadSize("50mb");
        application.setRequiredOs("Android 5.0 and up");
        application.setOfferedBy("WatsApp LLC");
        application.setReleasedOn("18-10-2010");


                PlayStore playStore=new PlayStore();
        boolean applicationAdded=playStore.addApplication(application);
        System.out.println(applicationAdded);

        if (applicationAdded){;
        }

    }
}
