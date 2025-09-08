package com.xworkz.passportapp.user;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PassportUser {

    private String givenName;
    private String sureName;
    private String email;
    private String cpvLocation;
    private int dob;
    private String loginId;
    private String passWord;
    private String confirmPassword;
    private String hintQuestion;
    private String hintAnswer;
    private  String captcha;
    private boolean isEmailLoginSame;

}
