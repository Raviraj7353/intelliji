package com.xworkz.store.app;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

public class Application {

    private int applicationId;

    private String applicationName;

    private String appVersion;

    private String updatedOn;

    private long downloads;

    private String downloadSize;

    private String requiredOs;

    private String offeredBy;

    private String releasedOn;


}
