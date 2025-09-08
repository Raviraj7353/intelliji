package com.xworkz.library;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Library {

        private  int  libraryId;
        private String libraryName;
        private String address ;
        private String openingTime;
        private int totalBooks;
        private  String closingTime;
}

